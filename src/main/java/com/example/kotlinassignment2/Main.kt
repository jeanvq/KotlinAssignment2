package com.example.kotlinassignment2

/**
 * Challenge A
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
                // Leave non-letters (spaces, digits, punctuation) untouched.
                result.append(char)
            }
        }
    }

    return result.toString()
}

/**
 * Challenge B
 * Checks whether two strings are anagrams of each other.
 * The comparison ignores spaces, punctuation, and letter case.
 *
 * Example: areAnagrams("listen", "silent") -> true
 */
fun areAnagrams(first: String, second: String): Boolean {
    fun normalize(text: String): List<Char> {
        return text
            .lowercase()
            .filter { it.isLetterOrDigit() }
            .toList()
            .sorted()
    }

    return normalize(first) == normalize(second)
}

/**
 * Challenge C
 * Checks whether a string contains a substring without using String.contains().
 * This is done manually by comparing each possible starting position.
 *
 * Example: hasSubstring("Kotlin programming", "program") -> true
 */
fun hasSubstring(text: String, substring: String): Boolean {
    // An empty substring is considered to exist in any string.
    if (substring.isEmpty()) return true

    // If the substring is longer than the text, it cannot be found.
    if (substring.length > text.length) return false

    for (startIndex in 0..text.length - substring.length) {
        var matches = true

        for (substringIndex in substring.indices) {
            if (text[startIndex + substringIndex] != substring[substringIndex]) {
                matches = false
                break
            }
        }

        if (matches) return true
    }

    return false
}

/**
 * Challenge D
 * Returns the longest word in a string.
 * Punctuation is ignored when deciding the word length.
 * If multiple words have the same maximum length, the first one is returned.
 *
 * Example: longestWord("Kotlin is really enjoyable") -> "enjoyable"
 */
fun longestWord(input: String): String {
    var longest = ""
    val currentWord = StringBuilder()

    fun checkCurrentWord() {
        if (currentWord.length > longest.length) {
            longest = currentWord.toString()
        }
        currentWord.clear()
    }

    for (char in input) {
        if (char.isLetterOrDigit()) {
            currentWord.append(char)
        } else {
            checkCurrentWord()
        }
    }

    // Check the final word in case the string does not end with punctuation or a space.
    checkCurrentWord()

    return longest
}

fun main() {
    println("=== Challenge A: Shift Encryption ===")
    println(shiftEncrypt("abc", 1))                // expected: bcd
    println(shiftEncrypt("xyz", 1))                // expected: yza
    println(shiftEncrypt("Hello, World!", 3))      // expected: Khoor, Zruog!
    println(shiftEncrypt("abc", -1))               // expected: zab

    println("\n=== Challenge B: Anagram Checker ===")
    println(areAnagrams("listen", "silent"))       // expected: true
    println(areAnagrams("Dormitory", "Dirty room")) // expected: true
    println(areAnagrams("hello", "world"))         // expected: false

    println("\n=== Challenge C: Manual Substring Checker ===")
    println(hasSubstring("Kotlin programming", "program")) // expected: true
    println(hasSubstring("Hello world", "world"))          // expected: true
    println(hasSubstring("Hello world", "Kotlin"))         // expected: false
    println(hasSubstring("abc", ""))                       // expected: true

    println("\n=== Challenge D: Longest Word ===")
    println(longestWord("Kotlin is really enjoyable"))       // expected: enjoyable
    println(longestWord("The quick brown fox jumps"))        // expected: quick
    println(longestWord("Hello, extraordinary world!"))     // expected: extraordinary
}
