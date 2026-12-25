package com.example.bookshelf.data

import com.example.bookshelf.model.Book
import com.example.bookshelf.network.BookshelfApiService

interface BookshelfRepository {
    suspend fun getBooks(query: String = DEFAULT_QUERY): List<Book>

    companion object {
        const val DEFAULT_QUERY = "science fiction"
    }
}

class NetworkBookshelfRepository(
    private val api: BookshelfApiService,
    private val apiKey: String? = null
) : BookshelfRepository {
    override suspend fun getBooks(query: String): List<Book> {
        // Ищем книги по выбранной теме и запрашиваем детали и обложку каждой книги.
        val ids = api.searchBooks(query, key = apiKey).items.orEmpty().distinctBy { it.id }
        return ids.map { item ->
            val volume = api.getVolume(item.id, apiKey)
            val info = volume.volumeInfo
            val url = info?.imageLinks?.thumbnail ?: info?.imageLinks?.smallThumbnail
            val author = info?.authors?.joinToString(", ").orEmpty()
            Book(
                id = volume.id,
                title = info?.title.orEmpty(),
                author = author,
                imgSrc = url?.replaceFirst("http://", "https://")
            )
        }
    }
}
