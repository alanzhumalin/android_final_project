package com.example.acoustics.utils


import android.util.Base64
import org.json.JSONObject

object JwtUtils {

    fun getUserIdFromJwt(token: String): Long? {
        return try {
            val pure = token.removePrefix("Bearer ").trim()
            val parts = pure.split(".")
            if (parts.size < 2) return null

            val payload = parts[1]
            val decoded = String(
                Base64.decode(payload.base64UrlToBase64(), Base64.DEFAULT)
            )

            val json = JSONObject(decoded)
            json.optLong("user_id", -1L).takeIf { it > 0 }
        } catch (_: Exception) {
            null
        }
    }

    private fun String.base64UrlToBase64(): String {
        var s = replace('-', '+').replace('_', '/')
        while (s.length % 4 != 0) s += "="
        return s
    }
}
