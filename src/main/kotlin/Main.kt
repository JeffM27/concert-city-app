import model.Tour
import model.TourStop
import model.Venue
import persistence.XMLSerializer
import service.ReportService
import service.TourService
import service.TourStopService
import service.VenueService
import utils.readNextBoolean
import utils.readNextDouble
import utils.readNextInt
import utils.readNextLine
import java.io.File

val tourService =
    TourService(
        XMLSerializer(File("tours.xml")),
    )

val venueService =
    VenueService(
        XMLSerializer(File("venues.xml")),
    )

val tourStopService =
    TourStopService(
        tourService,
        venueService,
        XMLSerializer(File("tourstops.xml")),
    )

val reportService =
    ReportService(
        tourService,
        venueService,
        tourStopService,
    )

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

fun tourStopMenu(): Int {
    print(
        """
        > ------------------------------------
        > |         TOUR STOP MENU           |
        > ------------------------------------
        > | 1) Assign Venue to Tour          |
        > | 2) List All Tour Stops           |
        > | 3) List Venues for a Tour        |
        > | 4) List Tours for a Venue        |
        > | 5) Update Tour Stop              |
        > | 6) Remove Tour Stop              |
        > ------------------------------------
        > | 0) Return to Main Menu           |
        > ------------------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runTourStopMenu() {
    var input: Int

    do {
        input = tourStopMenu()

        when (input) {
            1 -> addTourStop()
            2 -> listTourStops()
            3 -> listVenuesForTour()
            4 -> listToursForVenue()
            5 -> updateTourStop()
            6 -> deleteTourStop()
            0 -> println("Returning to Main Menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun reportsMenu(): Int {
    print(
        """
        > ------------------------------------
        > |          REPORTS MENU            |
        > ------------------------------------
        > | 1) Tour Stop Report              |
        > | 2) Overall Tour Report           |
        > ------------------------------------
        > | 0) Return to Main Menu           |
        > ------------------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun runReportsMenu() {
    var input: Int

    do {
        input = reportsMenu()

        when (input) {
            1 -> tourStopReport()
            2 -> overallTourReport()
            0 -> println("Returning to Main Menu")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun searchMenu(): Int {
    print(
        """
        > ------------------------------------
        > |       SEARCH AND FILTER          |
        > ------------------------------------
        > | 1) Search Tours by Name          |
        > | 2) Search Tours by Artist        |
        > | 3) Filter Tours by Genre         |
        > | 4) Filter Tours by Year          |
        > | 5) Filter Tours by Status        |
        > ------------------------------------
        > | 6) Search Venues by Name         |
        > | 7) Filter Venues by City         |
        > | 8) Filter Venues by Country      |
        > ------------------------------------
        > | 0) Return to Main Menu           |
        > ------------------------------------
        """.trimMargin(">"),
    )

    return readNextInt("\n==>> ")
}

fun mainMenu(): Int {
    print(
        """
        > ------------------------------
        > |      TOUR MANAGER APP      |
        > ------------------------------
        > | 1) Manage Tours            |
        > | 2) Manage Venues           |
        > | 3) Manage Tour Stops       |
        > | 4) Reports                 |
        > | 5) Search and Filter       |
        > | 6) Save Data               |
        > | 7) Load Data               |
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
            3 -> runTourStopMenu()
            4 -> runReportsMenu()
            5 -> runSearchMenu()
            6 -> saveData()
            7 -> loadData()
            0 -> println("Exiting App")
            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun main() {
    runMenu()
}

fun addTour() {
    val tourName = readNextLine("Enter tour name: ")
    val artist = readNextLine("Enter artist: ")
    val genre = readNextLine("Enter genre: ")
    val tourYear = readNextInt("Enter tour year: ")
    val isCurrentlyTouring = readNextBoolean("Currently touring (y/n): ")

    val tour = Tour(0, tourName, artist, genre, tourYear, isCurrentlyTouring)

    if (tourService.addTour(tour)) {
        println("Tour added successfully")
    } else {
        println("Invalid tour details. Tour was not added.")
    }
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

    if (tourName.isBlank() ||
        artist.isBlank() ||
        genre.isBlank() ||
        tourYear <= 0
    ) {
        println("Invalid tour details.")
        return
    }

    val updated =
        Tour(
            id,
            tourName,
            artist,
            genre,
            tourYear,
            isCurrentlyTouring,
        )

    if (tourService.updateTour(id, updated)) {
        println("Tour updated successfully")
    } else {
        println("Invalid tour details. Tour was not updated.")
    }
}

fun deleteTour() {
    listTours()

    if (tourService.numberOfTours() == 0) {
        return
    }

    val id = readNextInt("Enter ID to delete: ")

    if (tourService.deleteTour(id)) {
        tourStopService.deleteStopsForTour(id)

        println("Tour and associated tour stops deleted")
    } else {
        println("Tour not found")
    }
}

fun addVenue() {
    val name = readNextLine("Enter venue name: ")
    val country = readNextLine("Enter country: ")
    val city = readNextLine("Enter city: ")
    val population = readNextInt("Enter city population: ")
    val capacity = readNextInt("Enter venue capacity: ")
    val costPerSetup = readNextDouble("Enter setup cost: ")

    val venue = Venue(0, name, country, city, population, capacity, costPerSetup)

    if (venueService.addVenue(venue)) {
        println("Venue added successfully")
    } else {
        println("Invalid venue details. Venue was not added.")
    }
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

    if (name.isBlank() ||
        country.isBlank() ||
        city.isBlank() ||
        population <= 0 ||
        capacity <= 0 ||
        costPerSetup < 0
    ) {
        println("Invalid venue details.")
        return
    }

    if (!tourStopService.canUpdateVenueCapacity(id, capacity)) {
        println("Capacity cannot be lower than existing ticket sales.")
        return
    }

    val updated =
        Venue(
            id,
            name,
            country,
            city,
            population,
            capacity,
            costPerSetup,
        )

    if (venueService.updateVenue(id, updated)) {
        println("Venue updated successfully")
    } else {
        println("Invalid venue details. Venue was not updated.")
    }
}

fun deleteVenue() {
    listVenues()

    if (venueService.numberOfVenues() == 0) {
        return
    }

    val id = readNextInt("Enter ID to delete: ")

    if (venueService.deleteVenue(id)) {
        tourStopService.deleteStopsForVenue(id)

        println("Venue and associated tour stops deleted")
    } else {
        println("Venue not found")
    }
}

fun addTourStop() {
    if (tourService.numberOfTours() == 0 ||
        venueService.numberOfVenues() == 0
    ) {
        println("You must add a tour and a venue first.")
        return
    }

    listTours()
    val tourId = readNextInt("Enter Tour ID: ")

    if (tourService.findTourById(tourId) == null) {
        println("Tour not found")
        return
    }

    listVenues()
    val venueId = readNextInt("Enter Venue ID: ")

    val venue = venueService.findVenueById(venueId)

    if (venue == null) {
        println("Venue not found")
        return
    }

    if (tourStopService.findTourStop(tourId, venueId) != null) {
        println("This venue is already assigned to this tour.")
        return
    }

    println("Venue capacity: ${venue.capacity}")

    val ticketsSold = readNextInt("Tickets sold: ")
    val ticketPrice = readNextDouble("Ticket price (€): ")

    val tourStop =
        TourStop(
            tourId,
            venueId,
            ticketsSold,
            ticketPrice,
        )

    if (tourStopService.addTourStop(tourStop)) {
        println("Venue successfully assigned to tour")
    } else {
        println("Invalid ticket sales or ticket price")
    }
}

fun displayTourStop(tourStop: TourStop) {
    val tour = tourService.findTourById(tourStop.tourId)
    val venue = venueService.findVenueById(tourStop.venueId)

    println(
        "Tour: ${tour?.tourName} (ID: ${tourStop.tourId}) | " +
            "Venue: ${venue?.name} (ID: ${tourStop.venueId}) | " +
            "Tickets Sold: ${tourStop.ticketsSold} | " +
            "Ticket Price: €${tourStop.ticketPrice}",
    )
}

fun listTourStops() {
    if (tourStopService.numberOfTourStops() == 0) {
        println("No tour stops stored")
        return
    }

    println("All Tour Stops:")

    tourStopService.getTourStops().forEach {
        displayTourStop(it)
    }
}

fun listVenuesForTour() {
    if (tourService.numberOfTours() == 0) {
        println("No tours stored")
        return
    }

    listTours()

    val tourId = readNextInt("Enter Tour ID: ")
    val tour = tourService.findTourById(tourId)

    if (tour == null) {
        println("Tour not found")
        return
    }

    val stops = tourStopService.getStopsForTour(tourId)

    if (stops.isEmpty()) {
        println("No venues assigned to this tour")
    } else {
        println("Venues for ${tour.tourName}:")

        stops.forEach {
            displayTourStop(it)
        }
    }
}

fun listToursForVenue() {
    if (venueService.numberOfVenues() == 0) {
        println("No venues stored")
        return
    }

    listVenues()

    val venueId = readNextInt("Enter Venue ID: ")
    val venue = venueService.findVenueById(venueId)

    if (venue == null) {
        println("Venue not found")
        return
    }

    val stops = tourStopService.getStopsForVenue(venueId)

    if (stops.isEmpty()) {
        println("No tours assigned to this venue")
    } else {
        println("Tours visiting ${venue.name}:")

        stops.forEach {
            displayTourStop(it)
        }
    }
}

fun updateTourStop() {
    listTourStops()

    if (tourStopService.numberOfTourStops() == 0) {
        return
    }

    val tourId = readNextInt("Enter Tour ID: ")
    val venueId = readNextInt("Enter Venue ID: ")

    if (tourStopService.findTourStop(tourId, venueId) == null) {
        println("Tour stop not found")
        return
    }

    val ticketsSold = readNextInt("Updated tickets sold: ")
    val ticketPrice = readNextDouble("Updated ticket price (€): ")

    if (tourStopService.updateTourStop(
            tourId,
            venueId,
            ticketsSold,
            ticketPrice,
        )
    ) {
        println("Tour stop updated")
    } else {
        println("Invalid ticket sales or ticket price")
    }
}

fun deleteTourStop() {
    listTourStops()

    if (tourStopService.numberOfTourStops() == 0) {
        return
    }

    val tourId = readNextInt("Enter Tour ID: ")
    val venueId = readNextInt("Enter Venue ID: ")

    if (tourStopService.deleteTourStop(tourId, venueId)) {
        println("Tour stop removed")
    } else {
        println("Tour stop not found")
    }
}

fun tourStopReport() {
    listTourStops()

    if (tourStopService.numberOfTourStops() == 0) {
        return
    }

    val tourId = readNextInt("Enter Tour ID: ")
    val venueId = readNextInt("Enter Venue ID: ")

    val stop = tourStopService.findTourStop(tourId, venueId)

    if (stop == null) {
        println("Tour stop not found")
        return
    }

    val revenue = reportService.calculateRevenue(stop)
    val setupCost = reportService.calculateSetupCost(stop)
    val profit = reportService.calculateProfit(stop)
    val occupancy = reportService.calculateOccupancy(stop)

    println("\n--- Tour Stop Report ---")

    displayTourStop(stop)

    println("Ticket Revenue: €%,.2f".format(revenue))
    println("Setup Cost: €%,.2f".format(setupCost))
    println("Estimated Profit/Loss: €%,.2f".format(profit))
    println("Venue Occupancy: %,.2f%%".format(occupancy))
}

fun overallTourReport() {
    listTours()

    if (tourService.numberOfTours() == 0) {
        return
    }

    val tourId = readNextInt("Enter Tour ID: ")
    val tour = tourService.findTourById(tourId)

    if (tour == null) {
        println("Tour not found")
        return
    }

    val stops = tourStopService.getStopsForTour(tourId)

    if (stops.isEmpty()) {
        println("No tour stops assigned to this tour")
        return
    }

    val ticketsSold = reportService.calculateTourTicketSales(tourId)
    val revenue = reportService.calculateTourRevenue(tourId)
    val setupCosts = reportService.calculateTourSetupCosts(tourId)
    val profit = reportService.calculateTourProfit(tourId)

    println("\n--- Overall Tour Report ---")
    println("Tour: ${tour.tourName}")
    println("Artist: ${tour.artist}")
    println("Number of Tour Stops: ${stops.size}")
    println("Total Tickets Sold: $ticketsSold")
    println("Total Revenue: €%,.2f".format(revenue))
    println("Total Setup Costs: €%,.2f".format(setupCosts))
    println("Estimated Profit/Loss: €%,.2f".format(profit))
}

fun displayTourResults(results: List<Tour>) {
    if (results.isEmpty()) {
        println("No matching tours found")
    } else {
        println("\nMatching Tours (${results.size}):")
        results.forEach { println(it) }
    }
}

fun displayVenueResults(results: List<Venue>) {
    if (results.isEmpty()) {
        println("No matching venues found")
    } else {
        println("\nMatching Venues (${results.size}):")
        results.forEach { println(it) }
    }
}

fun readSearchText(prompt: String): String {
    var searchText: String

    do {
        searchText = readNextLine(prompt).trim()

        if (searchText.isBlank()) {
            println("Search text cannot be empty")
        }
    } while (searchText.isBlank())

    return searchText
}

fun runSearchMenu() {
    var input: Int

    do {
        input = searchMenu()

        when (input) {
            1 -> {
                val name = readSearchText("Enter tour name: ")
                displayTourResults(
                    tourService.searchByTourName(name),
                )
            }

            2 -> {
                val artist = readSearchText("Enter artist: ")
                displayTourResults(
                    tourService.searchByArtist(artist),
                )
            }

            3 -> {
                val genre = readSearchText("Enter genre: ")
                displayTourResults(
                    tourService.filterByGenre(genre),
                )
            }

            4 -> {
                val year = readNextInt("Enter tour year: ")
                displayTourResults(
                    tourService.filterByYear(year),
                )
            }

            5 -> {
                val status =
                    readNextBoolean(
                        "Currently touring (y/n): ",
                    )
                displayTourResults(
                    tourService.filterByTouringStatus(status),
                )
            }

            6 -> {
                val name = readSearchText("Enter venue name: ")
                displayVenueResults(
                    venueService.searchByVenueName(name),
                )
            }

            7 -> {
                val city = readSearchText("Enter city: ")
                displayVenueResults(
                    venueService.filterByCity(city),
                )
            }

            8 -> {
                val country = readSearchText("Enter country: ")
                displayVenueResults(
                    venueService.filterByCountry(country),
                )
            }

            0 -> println("Returning to Main Menu")

            else -> println("Invalid Option")
        }
    } while (input != 0)
}

fun saveData() {
    try {
        tourService.store()
        venueService.store()
        tourStopService.store()

        println("Data saved successfully")
    } catch (e: Exception) {
        println("Error saving data: ${e.message}")
    }
}

fun loadData() {
    if (!File("tours.xml").exists() ||
        !File("venues.xml").exists() ||
        !File("tourstops.xml").exists()
    ) {
        println("No complete saved dataset found")
        return
    }

    if (!readNextBoolean("Loading will replace current data. Continue (y/n): ")) {
        println("Load cancelled")
        return
    }

    try {
        tourService.load()
        venueService.load()
        tourStopService.load()

        println("Data loaded successfully")
    } catch (e: Exception) {
        println("Error loading data: ${e.message}")
        println("Data may have been partially loaded")
    }
}
