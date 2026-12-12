package br.com.denisecastro.contacomigo.ui.components.buttons

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.click
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SecondaryButtonTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun givenEnabledButton_whenDisplayed_thenShowsText() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = {}
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(BUTTON_TEXT)
            .assertIsDisplayed()
            .assertIsEnabled()
    }

    @Test
    fun givenEnabledButton_whenClicked_thenExecutesAction() {
        // Given
        var clickCount = 0

        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = { clickCount++ }
                )
            }
        }

        // When
        composeTestRule
            .onNodeWithText(BUTTON_TEXT)
            .performClick()

        // Then
        composeTestRule.runOnIdle {
            assertEquals(1, clickCount)
        }
    }

    @Test
    fun givenDisabledButton_whenClicked_thenDoesNotExecuteAction() {
        // Given
        var clickCount = 0

        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = { clickCount++ },
                    enabled = false,
                    modifier = Modifier.testTag(BUTTON_TAG)
                )
            }
        }

        // When
        composeTestRule
            .onNodeWithTag(BUTTON_TAG)
            .assertIsNotEnabled()
            .performTouchInput {
                click()
            }

        // Then
        composeTestRule.runOnIdle {
            assertEquals(0, clickCount)
        }
    }

    @Test
    fun givenLoadingButton_whenDisplayed_thenHidesText() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = {},
                    isLoading = true,
                    modifier = Modifier.testTag(BUTTON_TAG)
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(BUTTON_TAG)
            .assertIsDisplayed()
            .assertIsNotEnabled()
            .assert(
                SemanticsMatcher.keyIsDefined(
                    SemanticsProperties.StateDescription
                )
            )

        composeTestRule
            .onNodeWithText(BUTTON_TEXT)
            .assertDoesNotExist()
    }

    @Test
    fun givenLoadingButton_whenClicked_thenDoesNotExecuteAction() {
        // Given
        var clickCount = 0

        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = { clickCount++ },
                    isLoading = true,
                    modifier = Modifier.testTag(BUTTON_TAG)
                )
            }
        }

        // When
        composeTestRule
            .onNodeWithTag(BUTTON_TAG)
            .assertIsNotEnabled()
            .performTouchInput {
                click()
            }

        // Then
        composeTestRule.runOnIdle {
            assertEquals(0, clickCount)
        }
    }

    @Test
    fun givenButtonWithIcon_whenDisplayed_thenShowsIcon() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                SecondaryButton(
                    text = BUTTON_TEXT,
                    onClick = {},
                    leadingIcon = {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .testTag(ICON_TAG)
                        )
                    }
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(
                testTag = ICON_TAG,
                useUnmergedTree = true
            )
            .assertIsDisplayed()
    }

    private companion object {
        const val BUTTON_TEXT = "View details"
        const val BUTTON_TAG = "secondary_button"
        const val ICON_TAG = "leading_icon"
    }
}