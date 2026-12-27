# 🍏 MacroCount

<p align="center">
  <b>Una aplicación Android moderna desarrollada en Kotlin y Jetpack Compose para llevar el control diario de tus macronutrientes de forma rápida y sencilla.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-1.9%2B-purple?style=flat-square&logo=kotlin" alt="Kotlin">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-M3-blue?style=flat-square&logo=jetpackcompose" alt="Jetpack Compose">
  <img src="https://img.shields.io/badge/Room-SQLite-green?style=flat-square&logo=sqlite" alt="Room">
  <img src="https://img.shields.io/badge/Platform-Android-orange?style=flat-square&logo=android" alt="Android">
</p>

---

## 📱 Características Principales

- **Diseño Minimalista (Una sola pantalla - Home):** Sin registros, sin inicios de sesión y funcionando 100% offline (sin conexión a internet requerida).
- **Búsqueda Rápida:** Barra de búsqueda integrada para encontrar tus alimentos favoritos o frecuentes al instante por nombre.
- **Alimentos Favoritos ⭐:** Marca tus alimentos más consumidos con una estrella para que aparezcan siempre al principio de la lista.
- **Registro por Porciones:** Toca una tarjeta de alimento cada vez que lo consumas para sumar porciones, o ajusta con los botones `+` y `-`.
- **Resumen Diario de Macros:** Cálculo automático en tiempo real de **Proteínas**, **Carbohidratos**, **Grasas** y **Calorías** consumidas en el día (calculadas en memoria).
- **Gestión de Alimentos:** Agrega, edita o elimina tus propios alimentos y porciones personalizados con cálculo automático estimado de calorías.
- **Persistencia Local:** Los alimentos y tus favoritos se guardan de forma segura en el dispositivo utilizando **Room (SQLite)**.

---

## 🛠️ Tecnologías y Arquitectura

El proyecto sigue prácticas modernas de desarrollo Android y arquitectura limpia (MVVM):

- **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) con Material Design 3 (M3).
- **Arquitectura:** MVVM (Model-View-ViewModel) con StateFlow y Corrutinas de Kotlin.
- **Base de Datos:** [Room Persistence Library](https://developer.android.com/training/data-storage/room) con migraciones automáticas.
- **Gestión de Estado:** `collectAsStateWithLifecycle()` para un manejo eficiente del ciclo de vida.

---

## 🗂️ Estructura del Proyecto

```text
app/src/main/java/com/example/macrocount/
├── MainActivity.kt
├── data/
│   ├── Alimento.kt
│   ├── AlimentoDao.kt
│   ├── AppDatabase.kt
│   └── AlimentosIniciales.kt
├── repository/
│   └── AlimentoRepository.kt
├── viewmodel/
│   ├── HomeViewModel.kt
│   └── HomeViewModelFactory.kt
├── screens/
│   └── HomeScreen.kt
├── components/
│   ├── AlimentoCard.kt
│   ├── FormularioAlimentoDialog.kt
│   └── ResumenInferior.kt
├── ui/
│   └── theme/
│       └── Theme.kt
└── utils/
    └── Formato.kt
```

---

## 🚀 Cómo Ejecutar el Proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/MacroCount.git
   ```
2. Abre el proyecto en [Android Studio](https://developer.android.com/studio).
3. Sincroniza el proyecto con Gradle.
4. Conecta un dispositivo físico o inicia un emulador Android.
5. Ejecuta la aplicación (`Run 'app'`).

---

## 📦 Generar APK

Para compilar una APK de depuración (Debug) directamente desde la terminal con Gradle:

```bash
./gradlew app:assembleDebug
```

La APK generada estará disponible en:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 📄 Licencia

Este proyecto está bajo la licencia MIT. Siéntete libre de usarlo, modificarlo y adaptarlo a tus necesidades.
