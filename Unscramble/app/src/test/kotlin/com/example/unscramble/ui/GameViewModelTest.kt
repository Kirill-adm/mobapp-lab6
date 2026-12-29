package com.example.unscramble.ui

import com.example.unscramble.data.MAX_NO_OF_WORDS
import com.example.unscramble.data.SCORE_INCREASE
import com.example.unscramble.data.getUnscrambledWord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {

    private val viewModel = GameViewModel()

    @Test
    fun gameViewModel_CorrectWordGuessed_ScoreUpdatedAndErrorFlagUnset() {
        var currentGameUiState = viewModel.uiState.value
        val correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)
        viewModel.updateUserGuess(correctPlayerWord!!)
        viewModel.checkUserGuess()

        currentGameUiState = viewModel.uiState.value
        assertFalse(currentGameUiState.isGuessedWordWrong)
        assertEquals(SCORE_AFTER_FIRST_CORRECT_ANSWER, currentGameUiState.score)
    }

    @Test
    fun gameViewModel_IncorrectGuess_ErrorFlagSet() {
        val currentGameUiState = viewModel.uiState.value
        val correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)
        val wrongPlayerWord = correctPlayerWord!!.reversed() + "X"

        viewModel.updateUserGuess(wrongPlayerWord)
        viewModel.checkUserGuess()

        val updatedGameUiState = viewModel.uiState.value
        assertTrue(updatedGameUiState.isGuessedWordWrong)
        assertEquals(0, updatedGameUiState.score)
        assertEquals(currentGameUiState.currentScrambledWord,
            updatedGameUiState.currentScrambledWord)
    }

    @Test
    fun gameViewModel_Initialization_FirstWordLoaded() {
        val gameUiState = viewModel.uiState.value
        val unscrambledWord = getUnscrambledWord(gameUiState.currentScrambledWord)

        assertTrue(gameUiState.currentScrambledWord.isNotEmpty())
        assertEquals(1, gameUiState.currentWordCount)
        assertEquals(0, gameUiState.score)
        assertFalse(gameUiState.isGameOver)
        assertFalse(gameUiState.isGuessedWordWrong)
        assertTrue(unscrambledWord != null)
        assertTrue(unscrambledWord != gameUiState.currentScrambledWord)
    }

    @Test
    fun gameViewModel_AllWordsGuessed_UiStateUpdatedCorrectly() {
        var expectedScore = 0
        var currentGameUiState = viewModel.uiState.value
        var correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)

        repeat(MAX_NO_OF_WORDS) {
            expectedScore += SCORE_INCREASE
            viewModel.updateUserGuess(correctPlayerWord!!)
            viewModel.checkUserGuess()
            currentGameUiState = viewModel.uiState.value
            correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)
        }

        assertEquals(expectedScore, currentGameUiState.score)
        assertEquals(MAX_NO_OF_WORDS, currentGameUiState.currentWordCount)
        assertTrue(currentGameUiState.isGameOver)
    }

    @Test
    fun gameViewModel_WordSkipped_ScoreUnchangedAndWordCountIncreased() {
        var currentGameUiState = viewModel.uiState.value
        val correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)

        viewModel.skipWord()
        currentGameUiState = viewModel.uiState.value

        assertEquals(0, currentGameUiState.score)
        assertEquals(2, currentGameUiState.currentWordCount)
        assertFalse(currentGameUiState.isGuessedWordWrong)
        assertTrue(correctPlayerWord != getUnscrambledWord(currentGameUiState.currentScrambledWord))
    }

    @Test
    fun shuffleLetters_WhenShuffledEqualsOriginal_ReversesWord() {
        val letters = mutableListOf('d', 'o', 'g')
        assertEquals("god", viewModel.shuffleLetters("dog", letters))
        assertEquals(listOf('g', 'o', 'd'), letters)
    }

    @Test
    fun shuffleLetters_WhenShuffledDiffers_KeepsShuffledWord() {
        val letters = mutableListOf('o', 'g', 'd')
        assertEquals("ogd", viewModel.shuffleLetters("dog", letters))
    }

    companion object {
        private const val SCORE_AFTER_FIRST_CORRECT_ANSWER = SCORE_INCREASE
    }
}
