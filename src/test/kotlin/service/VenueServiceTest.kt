package service

import model.Venue
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class VenueServiceTest {
    private lateinit var venueService: VenueService
    private lateinit var crokePark: Venue
    private lateinit var avivaStadium: Venue

    @BeforeEach
    fun setup() {
        venueService = VenueService()

        crokePark =
            Venue(
                0,
                "Croke Park",
                "Ireland",
                "Dublin",
                592713,
                82300,
                150000.0,
            )

        avivaStadium =
            Venue(
                0,
                "Aviva Stadium",
                "Ireland",
                "Dublin",
                592713,
                51700,
                100000.0,
            )
    }

    @Test
    fun `adding a venue increases the number of venues`() {
        venueService.addVenue(crokePark)

        assertEquals(1, venueService.numberOfVenues())
    }

    @Test
    fun `adding multiple venues assigns unique IDs`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        assertEquals(2, venueService.numberOfVenues())
        assertNotEquals(crokePark.id, avivaStadium.id)
    }

    @Test
    fun `listing venues returns all stored venues`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        assertEquals(2, venueService.getVenues().size)
        assertTrue(venueService.getVenues().contains(crokePark))
        assertTrue(venueService.getVenues().contains(avivaStadium))
    }

    @Test
    fun `listing an empty venue collection returns an empty list`() {
        assertTrue(venueService.getVenues().isEmpty())
    }

    @Test
    fun `finding a venue with a valid ID returns the venue`() {
        venueService.addVenue(crokePark)

        assertEquals(
            crokePark,
            venueService.findVenueById(crokePark.id),
        )
    }

    @Test
    fun `finding a venue with an invalid ID returns null`() {
        venueService.addVenue(crokePark)

        assertNull(venueService.findVenueById(999))
    }

    @Test
    fun `finding a venue in an empty list returns null`() {
        assertNull(venueService.findVenueById(0))
    }

    @Test
    fun `updating a venue with a valid ID returns true`() {
        venueService.addVenue(crokePark)

        val updatedVenue =
            crokePark.copy(
                capacity = 85000,
                costPerSetup = 175000.0,
            )

        assertTrue(
            venueService.updateVenue(crokePark.id, updatedVenue),
        )

        assertEquals(
            updatedVenue,
            venueService.findVenueById(crokePark.id),
        )
    }

    @Test
    fun `updating a venue preserves its original ID`() {
        venueService.addVenue(crokePark)

        val originalId = crokePark.id

        val updatedVenue =
            crokePark.copy(
                id = 999,
                capacity = 85000,
            )

        assertTrue(
            venueService.updateVenue(originalId, updatedVenue),
        )

        assertEquals(
            originalId,
            venueService.findVenueById(originalId)?.id,
        )

        assertNull(venueService.findVenueById(999))
    }

    @Test
    fun `updating a venue with an invalid ID returns false`() {
        venueService.addVenue(crokePark)

        val updatedVenue =
            crokePark.copy(
                capacity = 85000,
            )

        assertFalse(
            venueService.updateVenue(999, updatedVenue),
        )

        assertEquals(1, venueService.numberOfVenues())

        assertEquals(
            crokePark,
            venueService.findVenueById(crokePark.id),
        )
    }

    @Test
    fun `updating a venue in an empty list returns false`() {
        assertFalse(
            venueService.updateVenue(0, crokePark),
        )

        assertEquals(0, venueService.numberOfVenues())
    }

    @Test
    fun `deleting a venue with a valid ID returns true`() {
        venueService.addVenue(crokePark)

        assertTrue(venueService.deleteVenue(crokePark.id))
        assertEquals(0, venueService.numberOfVenues())
        assertNull(venueService.findVenueById(crokePark.id))
    }

    @Test
    fun `deleting a venue with an invalid ID returns false`() {
        venueService.addVenue(crokePark)

        assertFalse(venueService.deleteVenue(999))
        assertEquals(1, venueService.numberOfVenues())
    }

    @Test
    fun `deleting a venue from an empty list returns false`() {
        assertFalse(venueService.deleteVenue(0))
    }

    @Test
    fun `deleting one venue does not remove other venues`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        venueService.deleteVenue(crokePark.id)

        assertEquals(1, venueService.numberOfVenues())
        assertEquals(
            avivaStadium,
            venueService.findVenueById(avivaStadium.id),
        )
    }

    @Test
    fun `deleted venue IDs are not reused`() {
        venueService.addVenue(crokePark)

        val deletedId = crokePark.id

        venueService.deleteVenue(deletedId)
        venueService.addVenue(avivaStadium)

        assertNotEquals(deletedId, avivaStadium.id)
    }

    @Test
    fun `searching by venue name returns partial case insensitive matches`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        val results = venueService.searchByVenueName("croke")

        assertEquals(1, results.size)
        assertTrue(results.contains(crokePark))
    }

    @Test
    fun `searching for an unknown venue returns an empty list`() {
        venueService.addVenue(crokePark)

        assertTrue(
            venueService.searchByVenueName("Unknown").isEmpty(),
        )
    }

    @Test
    fun `filtering by city returns matching venues`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        val results = venueService.filterByCity("dublin")

        assertEquals(2, results.size)
        assertTrue(results.contains(crokePark))
        assertTrue(results.contains(avivaStadium))
    }

    @Test
    fun `filtering by an unmatched city returns an empty list`() {
        venueService.addVenue(crokePark)

        assertTrue(
            venueService.filterByCity("London").isEmpty(),
        )
    }

    @Test
    fun `filtering by country returns matching venues`() {
        venueService.addVenue(crokePark)
        venueService.addVenue(avivaStadium)

        val results = venueService.filterByCountry("ireland")

        assertEquals(2, results.size)
        assertTrue(results.contains(crokePark))
        assertTrue(results.contains(avivaStadium))
    }

    @Test
    fun `filtering by an unmatched country returns an empty list`() {
        venueService.addVenue(crokePark)

        assertTrue(
            venueService.filterByCountry("France").isEmpty(),
        )
    }

    @Test
    fun `searching and filtering an empty venue collection returns empty lists`() {
        assertTrue(venueService.searchByVenueName("Croke").isEmpty())
        assertTrue(venueService.filterByCity("Dublin").isEmpty())
        assertTrue(venueService.filterByCountry("Ireland").isEmpty())
    }

    @Test
    fun `adding a venue with blank details is rejected`() {
        assertFalse(venueService.addVenue(crokePark.copy(name = "")))
        assertFalse(venueService.addVenue(crokePark.copy(city = "")))
        assertFalse(venueService.addVenue(crokePark.copy(country = "")))
        assertEquals(0, venueService.numberOfVenues())
    }

    @Test
    fun `adding a venue with invalid population is rejected`() {
        crokePark.population = -100

        assertFalse(venueService.addVenue(crokePark))
        assertEquals(0, venueService.numberOfVenues())
    }

    @Test
    fun `adding a venue with invalid capacity is rejected`() {
        crokePark.capacity = 0

        assertFalse(venueService.addVenue(crokePark))
        assertEquals(0, venueService.numberOfVenues())
    }

    @Test
    fun `adding a venue with negative setup cost is rejected`() {
        crokePark.costPerSetup = -100.0

        assertFalse(venueService.addVenue(crokePark))
        assertEquals(0, venueService.numberOfVenues())
    }

    @Test
    fun `adding a venue with non finite setup cost is rejected`() {
        assertFalse(
            venueService.addVenue(crokePark.copy(costPerSetup = Double.NaN)),
        )
        assertFalse(
            venueService.addVenue(crokePark.copy(costPerSetup = Double.POSITIVE_INFINITY)),
        )
    }

    @Test
    fun `updating a venue with invalid details is rejected`() {
        venueService.addVenue(crokePark)

        val updated = crokePark.copy(capacity = -100)

        assertFalse(venueService.updateVenue(crokePark.id, updated))
        assertEquals(crokePark, venueService.findVenueById(crokePark.id))
    }
}
