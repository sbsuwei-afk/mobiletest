package com.mobiletest.myapplication.data.local

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mobiletest.myapplication.data.model.entity.ApiPagerResponse
import com.mobiletest.myapplication.data.model.entity.Segment
import me.hgj.jetpackmvvm.core.appContext

/** Persistent booking cache backed by SharedPreferences. */
class BookingCache(
    private val gson: Gson = Gson(),
    private val now: () -> Long = System::currentTimeMillis
) {
    private val preferences by lazy {
        appContext.getSharedPreferences(PREFERENCES_NAME, 0)
    }

    fun readValid(): ApiPagerResponse<Segment>? {
        val json = preferences.getString(KEY_DATA, null) ?: return null
        val expiresAt = preferences.getLong(KEY_EXPIRES_AT, 0L)
        if (expiresAt <= now()) {
            clear()
            return null
        }

        return runCatching {
            val type = object : TypeToken<ApiPagerResponse<Segment>>() {}.type
            gson.fromJson<ApiPagerResponse<Segment>>(json, type)
        }.getOrElse {
            clear()
            null
        }
    }

    fun write(data: ApiPagerResponse<Segment>) {
        val fetchedAt = now()
        val expiresAt = BookingExpiryPolicy.calculateExpiry(
            expiryTime = data.expiryTime,
            durationSeconds = data.duration,
            fetchedAt = fetchedAt
        )
        preferences.edit()
            .putString(KEY_DATA, gson.toJson(data))
            .putLong(KEY_EXPIRES_AT, expiresAt)
            .apply()
    }

    private fun clear() {
        preferences.edit().remove(KEY_DATA).remove(KEY_EXPIRES_AT).apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "booking_cache"
        const val KEY_DATA = "booking_data"
        const val KEY_EXPIRES_AT = "booking_expires_at"
    }
}
