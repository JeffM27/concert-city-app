package model

/**
 * Represents a concert tour, including its artist,
 * genre, year and current touring status.
 */
data class Tour(
    var id: Int = 0,
    var tourName: String = "",
    var artist: String = "",
    var genre: String = "",
    var tourYear: Int = 0,
    var isCurrentlyTouring: Boolean = false,
) {
    override fun toString(): String =
        "$id: $tourName | Artist: $artist | Genre: $genre | Year: $tourYear | Currently Touring: $isCurrentlyTouring\n"
}
