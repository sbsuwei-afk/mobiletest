package com.mobiletest.myapplication.data.local

import java.time.Instant

/** Converts the service's absolute or relative validity fields into one expiry timestamp. */
object BookingExpiryPolicy {
    private const val DEFAULT_DURATION_SECONDS = 300L

    fun calculateExpiry(
        expiryTime: String?,
        durationSeconds: Long,
        fetchedAt: Long
    ): Long {
        val absoluteExpiry = expiryTime
            ?.takeIf { it.isNotBlank() }
            ?.let { runCatching { Instant.parse(it).toEpochMilli() }.getOrNull() }

        // A valid absolute expiry has priority, including a past value (already expired).
        if (absoluteExpiry != null) return absoluteExpiry
        val validDuration = durationSeconds.takeIf { it > 0 } ?: DEFAULT_DURATION_SECONDS
        return fetchedAt + validDuration * 1000L
    }
}
