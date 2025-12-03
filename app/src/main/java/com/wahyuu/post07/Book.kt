import java.io.Serializable

data class Book(
    val title: String,
    val releaseDate: String,
    val cover: String,
    val originalTitle: String,
    val pages: Int,
    val description: String
) : Serializable
