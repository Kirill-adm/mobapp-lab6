package com.example.unscramble.data

const val MAX_NO_OF_WORDS = 10
const val SCORE_INCREASE = 20

val allWords: Set<String> = setOf(
    "dog",
    "cat",
    "computer",
    "book",
    "phone",
    "tree",
    "teacher",
    "holiday",
    "space",
    "rainbow",
    "wind",
    "star",
    "apple",
    "school",
    "work",
    "music",
    "picture",
    "silence",
    "road",
    "cloud",
    "sun",
    "letter",
    "history",
    "nature",
    "health",
    "journey",
    "library",
    "travel",
    "university",
    "friend",
)

val testWords: List<String> = allWords.take(MAX_NO_OF_WORDS).toList()

fun getUnscrambledWord(scrambledWord: String): String? =
    allWords.firstOrNull { word ->
        word.length == scrambledWord.length &&
            word.toList().sorted() == scrambledWord.toList().sorted()
    }
