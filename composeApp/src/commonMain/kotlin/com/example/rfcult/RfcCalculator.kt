package com.example.rfcult

// commonMain/src/commonMain/kotlin/RfcCalculator.kt
object RfcCalculator {

    // Lista de palabras inconvenientes según el SAT (ejemplo representativo)
    private val palabrasInconvenientes = setOf(
        "BUEI", "BUEY", "CACA", "CACO", "CAGA", "CAGO", "CAKA", "CAKO",
        "COGE", "COGI", "COJA", "COJE", "COJI", "COJO", "COLA", "CULO",
        "FALO", "FETO", "GETA", "GUEI", "GUEY", "JETA", "JOTO", "KACA",
        "KACO", "KAGA", "KAGO", "KAKA", "KAKO", "KOGE", "KOGI", "KOJA",
        "KOJE", "KOJI", "KOJO", "KOLA", "KULO", "LILO", "LOCA", "LOCO",
        "LOKA", "LOKO", "MAME", "MAMO", "MEAR", "MEAS", "MEON", "MIAR",
        "MION", "MOCO", "MOKO", "MULA", "MULO", "NACA", "NACO", "PEDA",
        "PEDO", "PENE", "PIPI", "PITO", "POPO", "PUTA", "PUTO", "QULO",
        "RATA", "ROBA", "ROBE", "ROBO", "RUIN", "SENO", "TETA", "VACA",
        "VAGA", "VAGO", "VAKA", "VUEI", "VUEY", "WUEI", "WUEY"
    )

    fun calcular(nombre: String, paterno: String, materno: String, fechaNacimiento: String): String {
        if (nombre.isBlank() || paterno.isBlank() || fechaNacimiento.length < 6) return ""

        val nom = limpiarCadena(nombre)
        val pat = limpiarCadena(paterno)
        val mat = limpiarCadena(materno)

        // 1. Apellido Paterno: Primera letra + Primera vocal interna
        val letra1 = pat.firstOrNull() ?: 'X'
        val letra2 = pat.drop(1).firstOrNull { it in "AEIOU" } ?: 'X'

        // 2. Apellido Materno: Primera letra (o 'X' si no existe)
        val letra3 = if (mat.isNotEmpty()) mat.first() else 'X'

        // 3. Nombre: Ignorar José/María si hay más nombres
        val nombresArray = nom.split(" ")
        val nombreAUsar = if (nombresArray.size > 1 && (nombresArray[0] == "JOSE" || nombresArray[0] == "MARIA")) {
            nombresArray[1]
        } else {
            nombresArray[0]
        }
        val letra4 = nombreAUsar.firstOrNull() ?: 'X'

        // Construir las primeras 4 letras
        var letrasRfc = "$letra1$letra2$letra3$letra4"

        // 4. Filtro de Inconveniencia
        if (palabrasInconvenientes.contains(letrasRfc)) {
            letrasRfc = letrasRfc.substring(0, 3) + "X"
        }

        // 5. Fecha (Asumimos formato YYMMDD de entrada para simplificar, o extraer de un DDMMAAAA)
        // Si el usuario ingresa YYMMDD directamente, lo tomamos.
        val fecha = fechaNacimiento.take(6).filter { it.isDigit() }

        return "$letrasRfc$fecha"
    }

    private fun limpiarCadena(str: String): String {
        // En una app real, aquí se removerían acentos (ej. á -> a) y caracteres especiales.
        // Para simplificar sin librerías externas complejas de Java:
        return str.uppercase()
            .replace("Á", "A").replace("É", "E").replace("Í", "I")
            .replace("Ó", "O").replace("Ú", "U").trim()
    }
}