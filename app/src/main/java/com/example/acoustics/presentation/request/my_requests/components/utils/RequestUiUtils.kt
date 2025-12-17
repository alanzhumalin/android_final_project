package com.example.acoustics.presentation.request.my_requests.components.utils
import androidx.compose.runtime.Composable
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.ui.graphics.Color

@Composable
fun statusBg(status: String) = when (status.lowercase()) {
    "pending" -> Color(0xFFFFEB3B)
    "approved", "accepted", "successful","done", "completed" -> Color(0xFF1AC729)
    "rejected", "canceled","cancelled" -> Color(0xFFB40F0F)
    else -> Color(0xFF616161)
}
fun money(value: Long): String {
    val nf = NumberFormat.getInstance(
        Locale.Builder()
            .setLanguage("ru")
            .setRegion("RU")
            .build()
    )
    return nf.format(value)
}
