package com.example.valorant

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * Main entry point of the Valorant Agent application
 * Hosts the fragment container and initializes the AgentListFragment
 */
class MainActivity : AppCompatActivity() {

    /**
     * Initialize activity layout and load AgentListFragment on creation
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the main activity layout
        setContentView(R.layout.activity_main)

        // Load AgentListFragment into the fragment container
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, AgentListFragment())
            .commit()
    }
}