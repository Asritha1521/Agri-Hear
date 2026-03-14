package com.example.agrihear

object CommandProcessor {

    fun detectCrop(text: String): String? {
        val input = text.lowercase()

        return when {
            input.contains("rice") -> "rice"
            input.contains("cotton") -> "cotton"
            input.contains("maize") -> "maize"
            else -> null
        }
    }
}