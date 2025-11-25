package com.example.testui2

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testItemClickUpdatesText() {
        // Wait to see the initial state
        Thread.sleep(1000)

        // Check initial text of the first item
        onView(withId(R.id.recyclerView))
            .check(matches(hasDescendant(allOf(withId(R.id.textViewItem), withText("Item 0")))))

        // Perform click on the button of the first item
        // We use RecyclerViewActions to scroll to position and perform an action on a view inside the item
        onView(withId(R.id.recyclerView))
            .perform(
                RecyclerViewActions.actionOnItemAtPosition<MyAdapter.ViewHolder>(
                    0,
                    MyViewAction.clickChildViewWithId(R.id.buttonItem)
                )
            )

        // Wait to see the change
        Thread.sleep(1000)

        // Check that the text has changed
        onView(withId(R.id.recyclerView))
            .check(matches(hasDescendant(allOf(withId(R.id.textViewItem), withText("Clicked!")))))
            
        // Wait before finishing
        Thread.sleep(1000)
    }
}
