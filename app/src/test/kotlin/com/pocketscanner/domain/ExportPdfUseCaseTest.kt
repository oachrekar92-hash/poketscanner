package com.pocketscanner.domain

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ExportPdfUseCaseTest {

    private val useCase = ExportPdfUseCase()

    @Test
    fun `execute with empty pages returns empty pdf`() = runBlocking {
        val result = useCase.execute(emptyList())
        assertNotNull(result)
        // A minimal PDF is usually > 0 bytes
        assertTrue(result.isNotEmpty())
    }

    @Test
    fun `execute with non-existent files handles gracefully`() = runBlocking {
        val files = listOf(File("non_existent_1.jpg"), File("non_existent_2.jpg"))
        val result = useCase.execute(files)
        assertNotNull(result)
        assertTrue(result.isNotEmpty())
    }
}
