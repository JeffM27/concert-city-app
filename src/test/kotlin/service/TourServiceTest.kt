package service

import model.Tour
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class TourServiceTest {
    private lateinit var tourService: TourService
    private lateinit var erasTour: Tour
    private lateinit var coldplayTour: Tour
    private lateinit var divideTour: Tour

    @BeforeEach
    fun setup() {
        tourService = TourService()

        erasTour =
            Tour(
                0,
                "The Eras Tour",
                "Taylor Swift",
                "Pop",
                2024,
                false,
            )

        coldplayTour =
            Tour(
                0,
                "Music of the Spheres",
                "Coldplay",
                "Rock",
                2025,
                false,
            )

        divideTour =
            Tour(
                0,
                "Divide Tour",
                "Ed Sheeran",
                "Pop",
                2019,
                false,
            )
    }

    @Test
    fun `adding a tour increases the number of tours`() {
        tourService.addTour(erasTour)

        assertEquals(1, tourService.numberOfTours())
    }

    @Test
    fun `adding multiple tours increases the number of tours`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)
        tourService.addTour(divideTour)

        assertEquals(3, tourService.numberOfTours())
    }

    @Test
    fun `added tours have unique IDs`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)
        tourService.addTour(divideTour)

        assertNotEquals(erasTour.id, coldplayTour.id)
        assertNotEquals(erasTour.id, divideTour.id)
        assertNotEquals(coldplayTour.id, divideTour.id)
    }

    @Test
    fun `added tour contains the correct details`() {
        tourService.addTour(erasTour)

        val result = tourService.findTourById(erasTour.id)

        assertEquals(erasTour, result)
    }

    @Test
    fun `listing tours when no tours exist returns an empty list`() {
        assertTrue(tourService.getTours().isEmpty())
    }

    @Test
    fun `listing tours returns all stored tours`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)
        tourService.addTour(divideTour)

        val tours = tourService.getTours()

        assertEquals(3, tours.size)
        assertTrue(tours.contains(erasTour))
        assertTrue(tours.contains(coldplayTour))
        assertTrue(tours.contains(divideTour))
    }

    @Test
    fun `finding a tour with a valid ID returns the tour`() {
        tourService.addTour(erasTour)

        assertEquals(
            erasTour,
            tourService.findTourById(erasTour.id),
        )
    }

    @Test
    fun `finding a tour with an invalid ID returns null`() {
        tourService.addTour(erasTour)

        assertNull(tourService.findTourById(999))
    }

    @Test
    fun `finding a tour in an empty list returns null`() {
        assertNull(tourService.findTourById(0))
    }

    @Test
    fun `updating a tour with a valid ID returns true`() {
        tourService.addTour(erasTour)

        val updated =
            Tour(
                0,
                "The Eras Tour Updated",
                "Taylor Swift",
                "Pop",
                2025,
                true,
            )

        assertTrue(
            tourService.updateTour(erasTour.id, updated),
        )

        assertEquals(
            updated,
            tourService.findTourById(erasTour.id),
        )
    }

    @Test
    fun `updating a tour preserves its original ID`() {
        tourService.addTour(erasTour)

        val originalId = erasTour.id
        val updated = erasTour.copy(id = 999)

        tourService.updateTour(originalId, updated)

        assertEquals(
            originalId,
            tourService.findTourById(originalId)?.id,
        )
    }

    @Test
    fun `updating a tour with an invalid ID returns false`() {
        tourService.addTour(erasTour)

        assertFalse(
            tourService.updateTour(999, coldplayTour),
        )

        assertEquals(erasTour, tourService.findTourById(erasTour.id))
        assertEquals(1, tourService.numberOfTours())
    }

    @Test
    fun `updating a tour in an empty list returns false`() {
        assertFalse(tourService.updateTour(0, erasTour))
    }

    @Test
    fun `deleting a tour with a valid ID returns true`() {
        tourService.addTour(erasTour)

        assertTrue(tourService.deleteTour(erasTour.id))
        assertEquals(0, tourService.numberOfTours())
        assertNull(tourService.findTourById(erasTour.id))
    }

    @Test
    fun `deleting a tour with an invalid ID returns false`() {
        tourService.addTour(erasTour)

        assertFalse(tourService.deleteTour(999))
        assertEquals(1, tourService.numberOfTours())
    }

    @Test
    fun `deleting a tour from an empty list returns false`() {
        assertFalse(tourService.deleteTour(0))
    }

    @Test
    fun `deleting one tour does not remove other tours`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)

        tourService.deleteTour(erasTour.id)

        assertEquals(1, tourService.numberOfTours())
        assertEquals(
            coldplayTour,
            tourService.findTourById(coldplayTour.id),
        )
    }

    @Test
    fun `deleted IDs are not reused when adding new tours`() {
        tourService.addTour(erasTour)

        val deletedId = erasTour.id

        tourService.deleteTour(deletedId)
        tourService.addTour(coldplayTour)

        assertNotEquals(deletedId, coldplayTour.id)
    }

    @Test
    fun `searching by tour name returns partial case insensitive matches`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)
        tourService.addTour(divideTour)

        val results = tourService.searchByTourName("tour")

        assertEquals(2, results.size)
        assertTrue(results.contains(erasTour))
        assertTrue(results.contains(divideTour))
    }

    @Test
    fun `searching for an unknown tour name returns an empty list`() {
        tourService.addTour(erasTour)

        assertTrue(
            tourService.searchByTourName("Unknown").isEmpty(),
        )
    }

    @Test
    fun `searching by artist returns partial case insensitive matches`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)

        val results = tourService.searchByArtist("taylor")

        assertEquals(1, results.size)
        assertTrue(results.contains(erasTour))
    }

    @Test
    fun `searching for an unknown artist returns an empty list`() {
        tourService.addTour(erasTour)

        assertTrue(
            tourService.searchByArtist("Unknown").isEmpty(),
        )
    }

    @Test
    fun `filtering by genre returns matching tours`() {
        tourService.addTour(erasTour)
        tourService.addTour(coldplayTour)
        tourService.addTour(divideTour)

        val results = tourService.filterByGenre("pop")

        assertEquals(2, results.size)
        assertTrue(results.contains(erasTour))
        assertTrue(results.contains(divideTour))
    }

    @Test
    fun `filtering by an unknown genre returns an empty list`() {
        tourService.addTour(erasTour)

        assertTrue(
            tourService.filterByGenre("Unknown").isEmpty(),
        )
    }

    @Test
    fun `filtering by year returns matching tours`() {
        tourService.addTour(erasTour)
        tourService.addTour(divideTour)

        val results = tourService.filterByYear(2024)

        assertEquals(1, results.size)
        assertTrue(results.contains(erasTour))
    }

    @Test
    fun `filtering by an unmatched year returns an empty list`() {
        tourService.addTour(erasTour)

        assertTrue(
            tourService.filterByYear(1900).isEmpty(),
        )
    }

    @Test
    fun `filtering by active touring status returns active tours`() {
        coldplayTour.isCurrentlyTouring = true
        erasTour.isCurrentlyTouring = false

        tourService.addTour(coldplayTour)
        tourService.addTour(erasTour)

        val results = tourService.filterByTouringStatus(true)

        assertEquals(1, results.size)
        assertTrue(results.contains(coldplayTour))
    }

    @Test
    fun `filtering by inactive touring status returns inactive tours`() {
        coldplayTour.isCurrentlyTouring = true
        erasTour.isCurrentlyTouring = false

        tourService.addTour(coldplayTour)
        tourService.addTour(erasTour)

        val results = tourService.filterByTouringStatus(false)

        assertEquals(1, results.size)
        assertTrue(results.contains(erasTour))
    }

    @Test
    fun `searching and filtering an empty tour collection returns empty lists`() {
        assertTrue(tourService.searchByTourName("Tour").isEmpty())
        assertTrue(tourService.searchByArtist("Taylor").isEmpty())
        assertTrue(tourService.filterByGenre("Pop").isEmpty())
        assertTrue(tourService.filterByYear(2024).isEmpty())
        assertTrue(tourService.filterByTouringStatus(true).isEmpty())
    }

    @Test
    fun `adding a tour with a blank name is rejected`() {
        erasTour.tourName = ""

        assertFalse(tourService.addTour(erasTour))
        assertEquals(0, tourService.numberOfTours())
    }

    @Test
    fun `adding a tour with a blank artist or genre is rejected`() {
        assertFalse(tourService.addTour(erasTour.copy(artist = "")))
        assertFalse(tourService.addTour(erasTour.copy(genre = "")))
        assertEquals(0, tourService.numberOfTours())
    }

    @Test
    fun `adding a tour with an invalid year is rejected`() {
        erasTour.tourYear = -2024

        assertFalse(tourService.addTour(erasTour))
        assertEquals(0, tourService.numberOfTours())
    }

    @Test
    fun `updating a tour with invalid details is rejected`() {
        tourService.addTour(erasTour)

        val updated = erasTour.copy(tourName = "")

        assertFalse(tourService.updateTour(erasTour.id, updated))
        assertEquals(erasTour, tourService.findTourById(erasTour.id))
    }
}
