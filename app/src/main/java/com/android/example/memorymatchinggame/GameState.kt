package com.android.example.memorymatchinggame

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    var cards by mutableStateOf(listOf<Card>())
        private set

    var moves by mutableStateOf(0)
        private set

    var matches by mutableStateOf(0)
        private set

    // Add variables to track which cards are currently flipped
    var firstCard by mutableStateOf<Card?>(null)
        private set
    var secondCard by mutableStateOf<Card?>(null)
        private set

    // Add a variable to control whether cards can be flipped
    // (to prevent flipping more than 2 cards at once)
    var isFlipAllowed by mutableStateOf(true)
        private set

    var inProgress by mutableStateOf(false)
        private set

    var isGameWon by mutableStateOf(false)
        private set

    init {
        initializeGame()
    }

    fun initializeGame() {
        // Create pairs of cards with emojis
        val cardContents = listOf("🎮", "🎯", "🎨", "🎭", "🎪", "🎸", "🎺", "🎻")
        val cardPairs = (cardContents + cardContents).shuffled()

        cards = cardPairs.mapIndexed { index, content ->
            Card(id = index, content = content)
        }

        moves = 0
        matches = 0

        // Reset tracking variables
        firstCard = null
        secondCard = null
        isFlipAllowed = true
    }

    fun onCardClick(card: Card) {
        // Implement the card click logic
        // 1. Check if the card can be flipped (not already flipped/matched)
        if (inProgress || card.isFlipped || card.isMatched) {
            return
        }
        inProgress = true
        // 2. Handle the first card flip
        // 3. Handle the second card flip
        if (firstCard == null) {
            firstCard = card
            flipCards(setOf(card.id), true)
        } else if (secondCard == null) {
            secondCard = card
            flipCards(setOf(card.id), true)
        }
        val first = firstCard ?: run {
            inProgress = false
            return
        }
        val second = secondCard ?: run {
            inProgress = false
            return
        }
        // 4. Check for matches when two cards are flipped
        maybeCheckForMatch(first, second)
    }

    fun flipCards(cardIds: Set<Int>, isFlipped: Boolean) {
        // Update the cards list to flip the card with the given id
        cards = cards.map { card ->
            if (card.id in cardIds) {
                card.copy(isFlipped = isFlipped)
            } else {
                card
            }
        }
        if (isFlipped == false) {
            firstCard = null
            secondCard = null
        }
    }

    private fun matchCards(cardIds: Set<Int>) {
        // Update the cards list to match the cards with the given ids
        cards = cards.map { card ->
            if (card.id in cardIds) {
                card.copy(isMatched = true)
            } else {
                card
            }
        }
    }

    private fun maybeCheckForMatch(firstCard: Card, secondCard: Card) {
        // Check if the two flipped cards match
        val ids = setOf(firstCard.id, secondCard.id)
        // - If they match, mark them as matched and increment matches
        if (firstCard.content == secondCard.content) {
            matchCards(ids)
            this.firstCard = null
            this.secondCard = null
            matches += 1
            moves += 1
            inProgress = false
            // Return true if all pairs have been matched
            if (matches == 8) {
                isGameWon = true
            }
        } else {
            // - If they don't match, they should be flipped back (handled elsewhere)
            viewModelScope.launch {
                delay(1000)
                flipCards(cardIds = ids, isFlipped = false)
                // 5. Update the moves counter
                moves += 1
                inProgress = false
            }
        }
    }

    fun updateGameWonState(won: Boolean) {
        isGameWon = won
    }
}
