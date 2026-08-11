package com.example.kotlinassignment2

/**
 * Encrypts a string by shifting each letter's position in the alphabet
 * by the given key. Wraps around from 'z' to 'a' (and 'Z' to 'A').
 * Non-letter characters (spaces, punctuation, numbers) are left unchanged.
 *
 * Example: shiftEncrypt("abc", 1) -> "bcd"
 *          shiftEncrypt("xyz", 1) -> "yza"
 */
fun shiftEncrypt(input: String, key: Int): String {
    val result = StringBuilder()

    for (char in input) {
        when {
            char.isUpperCase() -> {
                // 'A' = 65 in ASCII/Unicode. Shift within 0-25 range, then wrap with modulo.
                val shifted = ((char - 'A' + key) % 26 + 26) % 26
                result.append('A' + shifted)
            }
            char.isLowerCase() -> {
                val shifted = ((char - 'a' + key) % 26 + 26) % 26
                result.append('a' + shifted)
            }
            else -> {
                // Leave non-letters (spaces, digits, punctuation) untouched
                result.append(char)
            }
        }
    }

    return result.toString()
}

fun main() {
    // Quick test of the encryption function
    println(shiftEncrypt("abc", 1))   // expected: bcd
    println(shiftEncrypt("xyz", 1))   // expected: yza
    println(shiftEncrypt("Hello, World!", 3)) // expected: Khoor, Zruog!
}