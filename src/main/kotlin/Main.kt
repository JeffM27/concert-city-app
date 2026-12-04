import model.Tour

fun main() {
    val tour = Tour(
        id = 1,
        tourName = "The Eras Tour",
        artist = "Taylor Swift",
        genre = "Pop",
        tourYear = 2024,
        isCurrentlyTouring = false
    )

    println(tour)
}