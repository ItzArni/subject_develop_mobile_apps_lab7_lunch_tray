package com.example.lunchtray
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
class LunchNavigationTest {
 @get:Rule val rule=createAndroidComposeRule<MainActivity>()
 @Test fun orderAllCoursesSubmitAndCancel() {
 rule.onNodeWithContentDescription("Back").assertDoesNotExist()
 rule.onNodeWithText("Start Order",ignoreCase=true).performClick()
 for(item in listOf("Cauliflower","Summer Salad","Lunch Roll")) {rule.onNodeWithText(item).performScrollTo().performClick();rule.onNodeWithText("Next",ignoreCase=true).performScrollTo().performClick()}
 rule.onNodeWithText("Order Summary").assertIsDisplayed()
 rule.onNodeWithText("Submit",ignoreCase=true).performScrollTo().performClick()
 rule.onNodeWithContentDescription("Back").assertDoesNotExist()
 rule.onNodeWithText("Start Order",ignoreCase=true).performClick()
 rule.onNodeWithText("Cancel",ignoreCase=true).performScrollTo().performClick()
 rule.onNodeWithText("Start Order",ignoreCase=true).assertIsDisplayed()
 }
}
