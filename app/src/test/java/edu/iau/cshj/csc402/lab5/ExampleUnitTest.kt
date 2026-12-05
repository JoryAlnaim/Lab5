
package com.example.lab5

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun courseCode_isNotEmpty() {
        val courseCode = "CSC402"
        assertTrue(courseCode.isNotEmpty())
    }

    @Test
    fun courseCode_startsWithCSC() {
        val courseCode = "CSC402"
        assertTrue(courseCode.startsWith("CSC"))
    }

    @Test
    fun courseCode_isCorrect() {
        val courseCode = "CSC402"
        assertEquals("CSC402", courseCode)
    }
}
