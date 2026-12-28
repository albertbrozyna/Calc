package com.example.test

import org.junit.Assert.assertEquals
import org.junit.Test

class ResultFormatTest {
    @Test
    fun largeResultKeepsItsZeros() {
        assertEquals("10000000000", deleteZerosAndTrim((100000.0 * 100000.0).toString()))
    }

    @Test
    fun resultIsCutToFourDecimalPlaces() {
        assertEquals("0.3333", deleteZerosAndTrim((1.0 / 3.0).toString()))
        assertEquals("0.3", deleteZerosAndTrim((0.1 + 0.2).toString()))
    }

    @Test
    fun wholeNumberHasNoDecimalPart() {
        assertEquals("100", deleteZerosAndTrim("100.0"))
        assertEquals("0", deleteZerosAndTrim("-0.0"))
        assertEquals("0", deleteZerosAndTrim("1.0E-5"))
    }

    @Test
    fun infinityIsNotChanged() {
        assertEquals("Infinity", deleteZerosAndTrim("Infinity"))
    }
}
