import model.Tour
import service.TourService

fun main() {
    val tourService = TourService()

    // Testing every TourService function
    tourService.addTour(
        Tour(
            tourName = "The Eras Tour",
            artist = "Taylor Swift",
            genre = "Pop",
            tourYear = 2024,
            isCurrentlyTouring = false
        )
    )

    tourService.addTour(
        Tour(
            tourName = "Music of the Spheres",
            artist = "Coldplay",
            genre = "Rock",
            tourYear = 2025,
            isCurrentlyTouring = false
        )
    )

    println("All Tours:")
    tourService.getTours().forEach { println(it) }

    // Test counting tours
    println("Number of tours: ${tourService.numberOfTours()}")

    println("Tour updated: " +
            tourService.updateTour(
                0,
                Tour(
                    tourName = "The Eras Tour",
                    artist = "Taylor Swift",
                    genre = "Pop",
                    tourYear = 2023,
                    isCurrentlyTouring = false
                )
            )
    )

    println(tourService.findTourById(0))

    println("Tour deleted: ${tourService.deleteTour(1)}")

    println("Remaining Tours:")
    tourService.getTours().forEach { println(it) }

    println("Number of tours: ${tourService.numberOfTours()}")
}