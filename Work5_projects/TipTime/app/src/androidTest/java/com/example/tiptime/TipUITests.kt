package com.example.tiptime

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class TipUITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculate_20_percent_tip() {
        composeTestRule.setContent {
            MaterialTheme {
                TipTimeLayout()
            }
        }
        composeTestRule.onNodeWithTag("amount").performTextInput("10")
        composeTestRule.onNodeWithTag("percent").performTextInput("20")
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        composeTestRule.onNodeWithTag("tipResult")
            .assertTextContains(expectedTip, substring = true)
    }

    @Test
    fun calculate_15_percent_tip_with_roundup() {
        composeTestRule.setContent {
            MaterialTheme {
                TipTimeLayout()
            }
        }
        composeTestRule.onNodeWithTag("amount").performTextInput("10")
        composeTestRule.onNodeWithTag("percent").performTextInput("15")
        composeTestRule.onNodeWithTag("roundUp").performClick()
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        composeTestRule.onNodeWithTag("tipResult")
            .assertTextContains(expectedTip, substring = true)
    }
}
