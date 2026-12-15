package br.com.denisecastro.contacomigo.ui.components.textfields

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.unit.dp

@RunWith(AndroidJUnit4::class)
class StandardTextFieldTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun givenTextField_whenDisplayed_thenShowsLabel() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    label = FIELD_LABEL
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(FIELD_LABEL)
            .assertIsDisplayed()
    }

    @Test
    fun givenEmptyTextField_whenDisplayed_thenShowsPlaceholder() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = FIELD_PLACEHOLDER
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(FIELD_PLACEHOLDER)
            .assertIsDisplayed()
    }

    @Test
    fun givenEnabledTextField_whenTyping_thenUpdatesValue() {
        // Given
        val value = mutableStateOf("")

        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = value.value,
                    onValueChange = {
                        value.value = it
                    },
                    modifier = Modifier.testTag(FIELD_TAG)
                )
            }
        }

        // When
        composeTestRule
            .onNodeWithTag(FIELD_TAG)
            .assertIsEnabled()
            .performTextInput(FIELD_VALUE)

        // Then
        composeTestRule.runOnIdle {
            assertEquals(FIELD_VALUE, value.value)
        }

        composeTestRule
            .onNodeWithText(FIELD_VALUE)
            .assertIsDisplayed()
    }

    @Test
    fun givenDisabledTextField_whenDisplayed_thenIsNotEnabled() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = FIELD_VALUE,
                    onValueChange = {},
                    enabled = false,
                    modifier = Modifier.testTag(FIELD_TAG)
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(FIELD_TAG)
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun givenInvalidTextField_whenDisplayed_thenShowsErrorMessage() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = FIELD_VALUE,
                    onValueChange = {},
                    isError = true,
                    errorMessage = ERROR_MESSAGE
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(ERROR_MESSAGE)
            .assertIsDisplayed()
    }

    @Test
    fun givenValidTextField_whenDisplayed_thenHidesErrorMessage() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = FIELD_VALUE,
                    onValueChange = {},
                    isError = false,
                    errorMessage = ERROR_MESSAGE
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(ERROR_MESSAGE)
            .assertDoesNotExist()
    }

    @Test
    fun givenTextFieldWithSupportingText_whenDisplayed_thenShowsSupportingText() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    supportingText = SUPPORTING_TEXT
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(SUPPORTING_TEXT)
            .assertIsDisplayed()
    }

    @Test
    fun givenInvalidTextFieldWithSupportingText_whenDisplayed_thenPrioritizesError() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = FIELD_VALUE,
                    onValueChange = {},
                    isError = true,
                    errorMessage = ERROR_MESSAGE,
                    supportingText = SUPPORTING_TEXT
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithText(ERROR_MESSAGE)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText(SUPPORTING_TEXT)
            .assertDoesNotExist()
    }

    @Test
    fun givenTextFieldWithLeadingIcon_whenDisplayed_thenShowsIcon() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    leadingIcon = {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .testTag(LEADING_ICON_TAG)
                        )
                    }
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(
                testTag = LEADING_ICON_TAG,
                useUnmergedTree = true
            )
            .assertIsDisplayed()
    }

    @Test
    fun givenTextFieldWithTrailingIcon_whenDisplayed_thenShowsIcon() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    trailingIcon = {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .testTag(TRAILING_ICON_TAG)
                        )
                    }
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(
                testTag = TRAILING_ICON_TAG,
                useUnmergedTree = true
            )
            .assertIsDisplayed()
    }

    @Test
    fun givenReadOnlyTextField_whenDisplayed_thenDoesNotAllowEditing() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = FIELD_VALUE,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.testTag(FIELD_TAG)
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(FIELD_TAG)
            .assertIsEnabled()
            .assert(!hasSetTextAction())

        composeTestRule
            .onNodeWithText(FIELD_VALUE)
            .assertIsDisplayed()
    }

    @Test
    fun givenTextFieldWithLabel_whenDisplayed_thenHasAccessibleLabel() {
        // Given
        composeTestRule.setContent {
            ContaComigoTheme {
                StandardTextField(
                    value = "",
                    onValueChange = {},
                    label = FIELD_LABEL,
                    modifier = Modifier.testTag(FIELD_TAG)
                )
            }
        }

        // When / Then
        composeTestRule
            .onNodeWithTag(FIELD_TAG)
            .assert(
                SemanticsMatcher.expectValue(
                    SemanticsProperties.ContentDescription,
                    listOf(FIELD_LABEL)
                )
            )
    }

    private companion object {
        const val FIELD_LABEL = "Full name"
        const val FIELD_PLACEHOLDER = "Enter your name"
        const val FIELD_VALUE = "Denise"
        const val FIELD_TAG = "standard_text_field"

        const val ERROR_MESSAGE = "Invalid value"
        const val SUPPORTING_TEXT = "Enter a valid value"
        const val LEADING_ICON_TAG = "leading_icon"
        const val TRAILING_ICON_TAG = "trailing_icon"
    }
}