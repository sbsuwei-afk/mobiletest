package com.mobiletest.myapplication

import com.mobiletest.myapplication.data.local.BookingExpiryPolicy
import org.junit.Assert.assertEquals
import org.junit.Test

class BookingExpiryPolicyTest {
    private val fetchedAt = 1_700_000_000_000L

    @Test
    fun `future expiryTime takes priority over duration`() {
        val expected = 1_800_000_000_000L
        assertEquals(
            expected,
            BookingExpiryPolicy.calculateExpiry("2027-01-15T08:00:00Z", 10, fetchedAt)
        )
    }

    @Test
    fun `duration is used when expiryTime is absent`() {
        assertEquals(
            fetchedAt + 60_000L,
            BookingExpiryPolicy.calculateExpiry(null, 60, fetchedAt)
        )
    }

    @Test
    fun `past expiryTime stays expired instead of extending duration`() {
        val expiredAt = 1_600_000_000_000L
        assertEquals(
            expiredAt,
            BookingExpiryPolicy.calculateExpiry("2020-09-13T12:26:40Z", 60, fetchedAt)
        )
    }

    @Test
    fun `default duration is used for invalid service validity`() {
        assertEquals(
            fetchedAt + 300_000L,
            BookingExpiryPolicy.calculateExpiry("invalid", 0, fetchedAt)
        )
    }
}
