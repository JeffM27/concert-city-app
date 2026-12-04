package service

import model.Tour
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class TourServiceTest {

    @Test
    fun `adding a tour increases the number of tours`() {
        val tourService = TourService()

        val tour = Tour(
            tourName = "The Eras Tour",
            artist = "Taylor Swift",
            genre = "Pop",
            tourYear = 2024,
            isCurrentlyTouring = false,
        )

        tourService.addTour(tour)

        assertEquals(1, tourService.numberOfTours())
    }
}