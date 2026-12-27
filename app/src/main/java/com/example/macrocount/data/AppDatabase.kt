package com.example.macrocount.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/** Base de datos local (SQLite con Room). Vive solo en el teléfono. */
@Database(entities = [Alimento::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun alimentoDao(): AlimentoDao

    companion object {
        /** Versión 2: se agrega la columna de calorías. Los alimentos ya guardados la reciben calculada con sus macros. */
        private val MIGRACION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `alimentos` ADD COLUMN `calorias` REAL NOT NULL DEFAULT 0")
                db.execSQL("UPDATE `alimentos` SET `calorias` = `proteinas` * 4 + `carbohidratos` * 4 + `grasas` * 9")
            }
        }

        /** Versión 3: se agrega la columna de favorito. */
        private val MIGRACION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `alimentos` ADD COLUMN `favorito` INTEGER NOT NULL DEFAULT 0")
            }
        }

        /** Se ejecuta solo cuando la base de datos se crea por primera vez: carga los alimentos de ejemplo. */
        private val CARGA_INICIAL = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                AlimentosIniciales.lista.forEach { a ->
                    db.execSQL(
                        "INSERT INTO `alimentos` (`nombre`, `porcion`, `proteinas`, `carbohidratos`, `grasas`, `calorias`, `favorito`) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?)",
                        arrayOf<Any?>(a.nombre, a.porcion, a.proteinas, a.carbohidratos, a.grasas, a.calorias, if (a.favorito) 1 else 0)
                    )
                }
            }
        }

        @Volatile
        private var instancia: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "macrocount.db"
                )
                    .addMigrations(MIGRACION_1_2, MIGRACION_2_3)
                    .addCallback(CARGA_INICIAL)
                    .build()
                    .also { instancia = it }
            }
    }
}
