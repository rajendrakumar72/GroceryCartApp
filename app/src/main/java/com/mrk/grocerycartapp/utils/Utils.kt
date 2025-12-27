package com.mrk.grocerycartapp.utils

import com.mrk.grocerycartapp.model.Country


fun getFlagEmojiFor(countryCode: String): String {
    if (countryCode.length != 2) return "🏳️"

    val firstChar = Character.codePointAt(countryCode.uppercase(), 0) - 0x41 + 0x1F1E6
    val secondChar = Character.codePointAt(countryCode.uppercase(), 1) - 0x41 + 0x1F1E6

    return String(Character.toChars(firstChar)) + String(Character.toChars(secondChar))
}

val countryList = listOf(
    Country("880", "BD", "Bangladesh"),
    Country("91", "IN", "India"),
    Country("1", "US", "United States"),
    Country("44", "GB", "United Kingdom"),
    Country("971", "AE", "United Arab Emirates")
)