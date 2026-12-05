import model.Tour
import service.TourService
import utils.readNextBoolean
import utils.readNextInt
import utils.readNextLine
import model.Venue
import service.VenueService
import utils.readNextDouble

val tourService = TourService()
val venueService = VenueService()

fun tourMenu(): Int {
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
        > |     0) Return           |
        > ---------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runTourMenu() {
    var input: Int

    do {
        input = tourMenu()

        when (input) {
            1 -> addTour()
            2 -> listTours()
            3 -> updateTour()
            4 -> deleteTour()
            0 -> println("Returning to Main Menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun venueMenu(): Int {
    print(
        """
        > ------------------------------
        > |         VENUE MENU         |
        > ------------------------------
        > | 1) Add Venue               |
        > | 2) List Venues             |
        > | 3) Update Venue            |
        > | 4) Delete Venue            |
        > ------------------------------
        > | 0) Return                  |
        > ------------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runVenueMenu() {
    var input: Int

    do {
        input = venueMenu()

        when (input) {
            1 -> addVenue()
            2 -> listVenues()
            3 -> updateVenue()
            4 -> deleteVenue()
            0 -> println("Returning to Main Menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun mainMenu(): Int {
    print(
        """
        > ------------------------------
        > |      TOUR MANAGER APP      |
        > ------------------------------
        > | 1) Manage Tours            |
        > | 2) Manage Venues           |
        > ------------------------------
        > | 0) Exit                    |
        > ------------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runMenu() {
    var input: Int

    do {
        input = mainMenu()

        when (input) {
            1 -> runTourMenu()
            2 -> runVenueMenu()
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

fun addVenue() {
    val name = readNextLine("Venue name: ")
    val country = readNextLine("Country: ")
    val city = readNextLine("City: ")
    val population = readNextInt("City population: ")
    val capacity = readNextInt("Venue capacity: ")
    val costPerSetup = readNextDouble("Setup cost (€): ")

    if (name.isBlank() || country.isBlank() ||
        city.isBlank() || population <= 0 ||
        capacity <= 0 || costPerSetup < 0
    ) {
        println("Invalid venue details.")
        return
    }

    venueService.addVenue(
        Venue(
            0,
            name,
            country,
            city,
            population,
            capacity,
            costPerSetup,
        ),
    )

    println("Venue added")
}

fun listVenues() {
    if (venueService.numberOfVenues() == 0) {
        println("No venues stored")
    } else {
        println("All Venues:")

        venueService.getVenues().forEach {
            println(it)
        }
    }
}

fun updateVenue() {
    listVenues()

    if (venueService.numberOfVenues() == 0) {
        return
    }

    val id = readNextInt("Enter ID to update: ")

    if (venueService.findVenueById(id) == null) {
        println("Venue not found")
        return
    }

    val name = readNextLine("Venue name: ")
    val country = readNextLine("Country: ")
    val city = readNextLine("City: ")
    val population = readNextInt("City population: ")
    val capacity = readNextInt("Venue capacity: ")
    val costPerSetup = readNextDouble("Setup cost (€): ")

    if (name.isBlank() || country.isBlank() ||
        city.isBlank() || population <= 0 ||
        capacity <= 0 || costPerSetup < 0
    ) {
        println("Invalid venue details.")
        return
    }

    val updated = Venue(
        id,
        name,
        country,
        city,
        population,
        capacity,
        costPerSetup,
    )

    if (venueService.updateVenue(id, updated)) {
        println("Venue updated")
    } else {
        println("Venue not found")
    }
}

fun deleteVenue() {
    listVenues()

    if (venueService.numberOfVenues() == 0) {
        return
    }

    val id = readNextInt("Enter ID to delete: ")

    if (venueService.deleteVenue(id)) {
        println("Venue deleted")
    } else {
        println("Venue not found")
    }
}