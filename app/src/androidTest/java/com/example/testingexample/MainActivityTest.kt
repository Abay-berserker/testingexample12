package com.example.testingexample

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testAddition() {
        onView(withId(R.id.number1)).perform(typeText("5"), closeSoftKeyboard())
        onView(withId(R.id.number2)).perform(typeText("3"), closeSoftKeyboard())
        onView(withId(R.id.buttonAdd)).perform(click())
        onView(withId(R.id.resultText)).check(matches(withText("Результат: 8")))
    }

    @Test
    fun testEvenNumber() {
        onView(withId(R.id.numberSingle)).perform(typeText("4"), closeSoftKeyboard())
        onView(withId(R.id.buttonEven)).perform(click())
        onView(withId(R.id.specialResultText)).check(matches(withText("Число 4 четное")))
    }
}