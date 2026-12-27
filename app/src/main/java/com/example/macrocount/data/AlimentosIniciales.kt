package com.example.macrocount.data

/**
 * Alimentos que vienen cargados la primera vez que se instala la app.
 * Son valores aproximados por porción: puedes editarlos o eliminarlos desde la app.
 *
 * Para cambiar la lista inicial, edita este archivo y reinstala la app
 * (la lista solo se carga cuando la base de datos se crea por primera vez).
 */
object AlimentosIniciales {
    val lista: List<Alimento> = listOf(
        // Carnes y pescados (pesados en crudo, 100 g)
        Alimento(nombre = "Pechuga de pollo cruda (genérica)", porcion = "100 g", proteinas = 22.5, carbohidratos = 0.0, grasas = 2.6, calorias = 120.0),
        Alimento(nombre = "Pulpa de cerdo cruda (genérica)", porcion = "100 g", proteinas = 20.5, carbohidratos = 0.0, grasas = 5.4, calorias = 136.0),
        Alimento(nombre = "Corte ganso vacuno crudo (genérico)", porcion = "100 g", proteinas = 22.0, carbohidratos = 0.0, grasas = 4.2, calorias = 128.0),
        Alimento(nombre = "Hamburguesa de pollo King (90 g)", porcion = "1 unidad", proteinas = 14.0, carbohidratos = 13.0, grasas = 8.5, calorias = 185.0),
        Alimento(nombre = "Hamburguesa de pollo King (185 g)", porcion = "1 unidad", proteinas = 28.5, carbohidratos = 26.5, grasas = 17.5, calorias = 380.0),
        Alimento(nombre = "Reineta cruda (genérica)", porcion = "100 g", proteinas = 19.5, carbohidratos = 0.0, grasas = 2.5, calorias = 102.0),
        Alimento(nombre = "Merluza cruda (genérica)", porcion = "100 g", proteinas = 16.5, carbohidratos = 0.0, grasas = 1.0, calorias = 76.0),
        Alimento(nombre = "Salmón crudo (genérico)", porcion = "100 g", proteinas = 20.4, carbohidratos = 0.0, grasas = 13.4, calorias = 208.0),

        // Huevos y conservas
        Alimento(nombre = "Huevo cocido (genérico)", porcion = "1 unidad", proteinas = 6.3, carbohidratos = 0.6, grasas = 5.3, calorias = 78.0),
        Alimento(nombre = "Huevo frito (genérico)", porcion = "1 unidad", proteinas = 6.3, carbohidratos = 0.4, grasas = 6.8, calorias = 90.0),
        Alimento(nombre = "Clara de huevo (genérica)", porcion = "1 unidad", proteinas = 3.6, carbohidratos = 0.2, grasas = 0.1, calorias = 17.0),
        Alimento(nombre = "Atún en agua (genérico)", porcion = "100 g", proteinas = 21.7, carbohidratos = 0.0, grasas = 0.8, calorias = 96.0),
        Alimento(nombre = "Jurel en conserva drenado (genérico)", porcion = "100 g", proteinas = 23.2, carbohidratos = 0.0, grasas = 6.3, calorias = 156.0),

        // Lácteos
        Alimento(nombre = "Leche descremada", porcion = "100 g", proteinas = 3.4, carbohidratos = 4.8, grasas = 0.2, calorias = 36.0),
        Alimento(nombre = "Yogurt Loncoleche Protein natural", porcion = "1 unidad", proteinas = 15.0, carbohidratos = 8.0, grasas = 0.5, calorias = 97.0),
        Alimento(nombre = "Yogurt Oikos griego sin endulzar", porcion = "100 g", proteinas = 9.0, carbohidratos = 4.0, grasas = 5.0, calorias = 97.0),
        Alimento(nombre = "Yogurt Colun light", porcion = "1 unidad", proteinas = 4.5, carbohidratos = 7.5, grasas = 0.2, calorias = 50.0),
        Alimento(nombre = "Quesillo Colun light", porcion = "100 g", proteinas = 15.5, carbohidratos = 2.8, grasas = 1.5, calorias = 88.0),
        Alimento(nombre = "Queso gouda (genérico)", porcion = "100 g", proteinas = 25.0, carbohidratos = 1.0, grasas = 30.0, calorias = 375.0),
        Alimento(nombre = "Queso mantecoso (genérico)", porcion = "100 g", proteinas = 23.3, carbohidratos = 1.7, grasas = 30.0, calorias = 367.0),

        // Pastas, arroces, panes y cereales
        Alimento(nombre = "Fideos Talliani cocidos", porcion = "100 g", proteinas = 5.7, carbohidratos = 30.7, grasas = 0.7, calorias = 158.0),
        Alimento(nombre = "Arroz blanco cocido (genérico)", porcion = "100 g", proteinas = 2.7, carbohidratos = 28.5, grasas = 0.3, calorias = 130.0),
        Alimento(nombre = "Arroz integral cocido (genérico)", porcion = "100 g", proteinas = 2.7, carbohidratos = 25.6, grasas = 1.0, calorias = 123.0),
        Alimento(nombre = "Pan de molde blanco Perfecto Kingsbury", porcion = "1 unidad", proteinas = 2.2, carbohidratos = 13.0, grasas = 0.9, calorias = 70.0),
        Alimento(nombre = "Pan de molde integral Fuchs", porcion = "1 unidad", proteinas = 3.2, carbohidratos = 12.5, grasas = 1.2, calorias = 74.0),
        Alimento(nombre = "Pan molde Castaño integral proteína multigrano", porcion = "1 unidad", proteinas = 5.0, carbohidratos = 11.5, grasas = 1.5, calorias = 80.0),
        Alimento(nombre = "Pan marraqueta (genérico)", porcion = "1 unidad", proteinas = 9.0, carbohidratos = 55.0, grasas = 1.0, calorias = 265.0),
        Alimento(nombre = "Pan hallulla (genérico)", porcion = "1 unidad", proteinas = 9.0, carbohidratos = 56.0, grasas = 4.5, calorias = 300.0),
        Alimento(nombre = "Avena en seco (genérica)", porcion = "100 g", proteinas = 13.3, carbohidratos = 66.7, grasas = 6.7, calorias = 380.0),
        Alimento(nombre = "Quinoa cocida (genérica)", porcion = "100 g", proteinas = 4.4, carbohidratos = 21.3, grasas = 1.9, calorias = 120.0),

        // Legumbres (cocidas, 100 g)
        Alimento(nombre = "Lentejas cocidas (genéricas)", porcion = "100 g", proteinas = 9.0, carbohidratos = 20.0, grasas = 0.4, calorias = 115.0),
        Alimento(nombre = "Porotos cocidos (genéricos)", porcion = "100 g", proteinas = 8.9, carbohidratos = 23.7, grasas = 0.5, calorias = 132.0),
        Alimento(nombre = "Garbanzos cocidos (genéricos)", porcion = "100 g", proteinas = 8.9, carbohidratos = 27.4, grasas = 2.6, calorias = 164.0),

        // Frutas (por unidad, sin marca)
        Alimento(nombre = "Plátano", porcion = "1 unidad", proteinas = 1.3, carbohidratos = 27.0, grasas = 0.4, calorias = 105.0),
        Alimento(nombre = "Manzana", porcion = "1 unidad", proteinas = 0.5, carbohidratos = 25.0, grasas = 0.3, calorias = 95.0),
        Alimento(nombre = "Naranja", porcion = "1 unidad", proteinas = 1.2, carbohidratos = 15.4, grasas = 0.2, calorias = 62.0),
        Alimento(nombre = "Mandarina", porcion = "1 unidad", proteinas = 0.7, carbohidratos = 11.7, grasas = 0.3, calorias = 47.0),
        Alimento(nombre = "Pera", porcion = "1 unidad", proteinas = 0.6, carbohidratos = 27.1, grasas = 0.2, calorias = 101.0),
        Alimento(nombre = "Durazno", porcion = "1 unidad", proteinas = 1.4, carbohidratos = 14.3, grasas = 0.4, calorias = 59.0),
        Alimento(nombre = "Kiwi", porcion = "1 unidad", proteinas = 0.8, carbohidratos = 10.1, grasas = 0.4, calorias = 42.0),

        // Verduras (sin marca, 100 g o 1 unidad)
        Alimento(nombre = "Palta", porcion = "1 unidad", proteinas = 2.0, carbohidratos = 9.0, grasas = 15.0, calorias = 160.0),
        Alimento(nombre = "Tomate", porcion = "1 unidad", proteinas = 1.1, carbohidratos = 4.8, grasas = 0.2, calorias = 22.0),
        Alimento(nombre = "Zanahoria", porcion = "1 unidad", proteinas = 0.6, carbohidratos = 5.8, grasas = 0.1, calorias = 25.0),
        Alimento(nombre = "Papa cocida", porcion = "100 g", proteinas = 2.0, carbohidratos = 20.7, grasas = 0.1, calorias = 87.0),
        Alimento(nombre = "Camote cocido", porcion = "100 g", proteinas = 1.4, carbohidratos = 17.7, grasas = 0.1, calorias = 76.0),
        Alimento(nombre = "Choclo cocido", porcion = "100 g", proteinas = 3.4, carbohidratos = 21.0, grasas = 1.5, calorias = 96.0),
        Alimento(nombre = "Lechuga", porcion = "100 g", proteinas = 1.4, carbohidratos = 2.9, grasas = 0.2, calorias = 15.0),
        Alimento(nombre = "Espinaca cruda", porcion = "100 g", proteinas = 2.9, carbohidratos = 3.6, grasas = 0.4, calorias = 23.0),
        Alimento(nombre = "Pepino", porcion = "100 g", proteinas = 0.7, carbohidratos = 3.6, grasas = 0.1, calorias = 15.0),
        Alimento(nombre = "Cebolla", porcion = "100 g", proteinas = 1.1, carbohidratos = 9.3, grasas = 0.1, calorias = 40.0),
        Alimento(nombre = "Brócoli cocido", porcion = "100 g", proteinas = 2.4, carbohidratos = 7.2, grasas = 0.4, calorias = 35.0),
        Alimento(nombre = "Zapallo cocido", porcion = "100 g", proteinas = 0.7, carbohidratos = 4.9, grasas = 0.1, calorias = 20.0),
        Alimento(nombre = "Zapallo italiano cocido", porcion = "100 g", proteinas = 1.1, carbohidratos = 2.7, grasas = 0.4, calorias = 15.0),
        Alimento(nombre = "Betarraga cocida", porcion = "100 g", proteinas = 1.7, carbohidratos = 10.0, grasas = 0.2, calorias = 44.0),
        Alimento(nombre = "Porotos verdes cocidos", porcion = "100 g", proteinas = 1.9, carbohidratos = 7.9, grasas = 0.3, calorias = 35.0),
        Alimento(nombre = "Champiñones", porcion = "100 g", proteinas = 3.1, carbohidratos = 3.3, grasas = 0.3, calorias = 22.0),
        Alimento(nombre = "Repollo", porcion = "100 g", proteinas = 1.3, carbohidratos = 5.8, grasas = 0.1, calorias = 25.0),
        Alimento(nombre = "Coliflor cocida", porcion = "100 g", proteinas = 1.8, carbohidratos = 4.1, grasas = 0.5, calorias = 23.0),
        Alimento(nombre = "Apio", porcion = "100 g", proteinas = 0.7, carbohidratos = 3.0, grasas = 0.2, calorias = 15.0),
        Alimento(nombre = "Pimentón", porcion = "100 g", proteinas = 1.0, carbohidratos = 6.0, grasas = 0.3, calorias = 29.0),

        // Grasas, frutos secos y otros (escalados a 100 g o 1 unidad)
        Alimento(nombre = "Almendras (genéricas)", porcion = "100 g", proteinas = 21.3, carbohidratos = 21.7, grasas = 50.0, calorias = 580.0),
        Alimento(nombre = "Nueces (genéricas)", porcion = "100 g", proteinas = 15.3, carbohidratos = 13.7, grasas = 65.3, calorias = 653.0),
        Alimento(nombre = "Mantequilla de maní (genérica)", porcion = "100 g", proteinas = 22.0, carbohidratos = 22.7, grasas = 51.3, calorias = 600.0),
        Alimento(nombre = "Aceite de oliva (genérico)", porcion = "100 g", proteinas = 0.0, carbohidratos = 0.0, grasas = 100.0, calorias = 884.0),
        Alimento(nombre = "Miel (genérica)", porcion = "100 g", proteinas = 0.0, carbohidratos = 82.0, grasas = 0.0, calorias = 304.0),
        Alimento(nombre = "Empanada de pino frita (genérica)", porcion = "1 unidad", proteinas = 11.0, carbohidratos = 38.0, grasas = 19.0, calorias = 365.0),
        Alimento(nombre = "Empanada de pino al horno (genérica)", porcion = "1 unidad", proteinas = 18.0, carbohidratos = 60.0, grasas = 20.0, calorias = 490.0)
    )
}