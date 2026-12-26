package com.akillizeka

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionGeneratorTest {
    private val categories = listOf(
        "Hafıza", "Dikkat", "Mantık", "Matematik", "Kelime", "Görsel zekâ",
        "Problem çözme", "Uzamsal zekâ", "Bilim", "Kodlama", "Sosyal-duygusal", "Günlük yaşam"
    )

    @Test
    fun everyCategoryHasUsableQuestionTemplates() {
        categories.forEachIndexed { index, category ->
            (0..2).forEach { variant ->
                val game = Game(index * 3 + variant + 1, "Test", category, "⭐", 1)
                val question = questionFor(game)
                assertFalse(question.prompt.isBlank())
                assertEquals(3, question.options.size)
                assertTrue(question.options.contains(question.answer))
                assertFalse(question.hint.isBlank())
            }
        }
    }

    @Test
    fun generatedMathQuestionsHaveCorrectAnswerAmongChoices() {
        (1..100).forEach { id ->
            val question = questionFor(Game(id, "Math", "Matematik", "🔢", 1))
            assertTrue(question.options.contains(question.answer))
            assertEquals(3, question.options.distinct().size)
        }
    }
}
