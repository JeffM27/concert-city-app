import model.Tour
import service.TourService
import utils.readNextBoolean
import utils.readNextInt
import utils.readNextLine

val tourService = TourService()

fun mainMenu(): Int {
    print(
        """
        > ---------------------------
        > |     TOUR MANAGER APP    |
        > ---------------------------
        > | TOUR MENU               |
        > |     1) Add a tour       |
        > |     2) List tours       |
        > |     3) Update tour      |
        > |     4) Delete tour      |
        > ---------------------------
        > |     0) Exit             |
        > ---------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runMenu() {
    var input: Int

    do {
        input = mainMenu()

        when (input) {
            1 -> addTour()
            2 -> listTours()
            3 -> updateTour()
            4 -> deleteTour()
            0 -> println("Exiting App")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun main() {
    runMenu()
}

fun addTour() {
    val tourName = readNextLine("Tour Name: ")
    val artist = readNextLine("Artist: ")
    val genre = readNextLine("Genre: ")
    val tourYear = readNextInt("Tour Year: ")
    val isCurrentlyTouring =
        readNextBoolean("Currently Touring (y/n): ")

    if (tourName.isBlank() || artist.isBlank() ||
        genre.isBlank() || tourYear <= 0
    ) {
        println("Invalid tour details.")
        return
    }

    tourService.addTour(
        Tour(
            0,
            tourName,
            artist,
            genre,
            tourYear,
            isCurrentlyTouring,
        ),
    )

    println("Tour added")
}

fun listTours() {
    if (tourService.numberOfTours() == 0) {
        println("No tours stored")
    } else {
        println("All Tours:")
        tourService.getTours().forEach {
            println(it)
        }
    }
}

fun updateTour() {
    listTours()

    if (tourService.numberOfTours() == 0) {
        return
    }

    val id = readNextInt("Enter ID to update: ")

    if (tourService.findTourById(id) == null) {
        println("Tour not found")
        return
    }

    val tourName = readNextLine("Tour name: ")
    val artist = readNextLine("Artist: ")
    val genre = readNextLine("Genre: ")
    val tourYear = readNextInt("Tour year: ")
    val isCurrentlyTouring =
        readNextBoolean("Currently touring (y/n): ")

    if (tourName.isBlank() || artist.isBlank() ||
        genre.isBlank() || tourYear <= 0
    ) {
        println("Invalid tour details.")
        return
    }

    val updated = Tour(
        id,
        tourName,
        artist,
        genre,
        tourYear,
        isCurrentlyTouring,
    )

    if (tourService.updateTour(id, updated)) {
        println("Tour updated")
    } else {
        println("Tour not found")
    }
}

fun deleteTour() {
    listTours()

    if (tourService.numberOfTours() == 0) {
        return
    }

    val id = readNextInt("Enter ID to delete: ")

    if (tourService.deleteTour(id)) {
        println("Tour deleted")
    } else {
        println("Tour not found")
    }
}