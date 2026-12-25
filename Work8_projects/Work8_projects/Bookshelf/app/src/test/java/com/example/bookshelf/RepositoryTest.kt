package com.example.bookshelf

import com.example.bookshelf.data.NetworkBookshelfRepository
import com.example.bookshelf.model.Book
import com.example.bookshelf.model.BookId
import com.example.bookshelf.model.BookSearchResponse
import com.example.bookshelf.model.BookVolume
import com.example.bookshelf.model.ImageLinks
import com.example.bookshelf.model.VolumeInfo
import com.example.bookshelf.network.BookshelfApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class RepositoryTest {
    @Test
    fun repositoryReturnsData() = runTest {
        val requestedIds = mutableListOf<String>()
        var requestedQuery = ""
        val fake = object : BookshelfApiService {
            override suspend fun searchBooks(query: String, limit: Int, key: String?): BookSearchResponse {
                requestedQuery = query
                return BookSearchResponse(listOf(BookId("1")))
            }

            override suspend fun getVolume(id: String, key: String?): BookVolume {
                requestedIds.add(id)
                return BookVolume(
                    id = id,
                    volumeInfo = VolumeInfo(
                        title = "Dune",
                        authors = listOf("Frank Herbert"),
                        imageLinks = ImageLinks("http://example.org/cover.png")
                    )
                )
            }
        }
        val repository = NetworkBookshelfRepository(fake)
        val result = repository.getBooks("science fiction")
        assertEquals("science fiction", requestedQuery)
        assertEquals(listOf("1"), requestedIds)
        assertEquals(
            listOf(Book("1", "Dune", "Frank Herbert", "https://example.org/cover.png")),
            result
        )
    }
}
