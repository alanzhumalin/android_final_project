package com.example.acoustics.core.util

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatIsoDate(iso: String): String {
    return try {
        val instant = Instant.parse(iso)

        val formatter = DateTimeFormatter
            .ofPattern("dd MMM yyyy, HH:mm")
            .withLocale(Locale.ENGLISH)
            .withZone(ZoneId.systemDefault())

        formatter.format(instant)
    } catch (_: Exception) {
        iso
    }
}
