package utils

fun readNextInt(prompt: String = ""): Int {
    while (true) {
        print(prompt)

        val value = readln().trim().toIntOrNull()

        if (value != null) {
            return value
        }

        println("Please enter a valid integer.")
    }
}

fun readNextLine(prompt: String = ""): String {
    print(prompt)
    return readln()
}

fun readNextBoolean(prompt: String = ""): Boolean {
    while (true) {
        print(prompt)

        when (readln().trim().lowercase()) {
            "y", "yes", "true" -> return true
            "n", "no", "false" -> return false
            else -> println("Please enter yes or no.")
        }
    }
}

fun readNextDouble(prompt: String = ""): Double {
    while (true) {
        print(prompt)

        val value = readln().trim().toDoubleOrNull()

        if (value != null && value.isFinite()) {
            return value
        }

        println("Please enter a valid number.")
    }
}
