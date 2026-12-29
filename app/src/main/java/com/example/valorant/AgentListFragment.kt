package com.example.valorant

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.valorant.data.RetrofitClient
import kotlinx.coroutines.launch

/**
 * Fragment for displaying list of Valorant Agents
 * Handles API data fetching, RecyclerView setup and navigation to detail fragment
 */
class AgentListFragment : Fragment(R.layout.fragment_agent_list) {
    // RecyclerView and adapter instances for agent list
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AgentAdapter

    /**
     * Initialize RecyclerView, adapter and load agent data after view creation
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize RecyclerView from layout
        recyclerView = view.findViewById(R.id.recyclerView)

        // Initialize adapter with empty list and item click listener
        adapter = AgentAdapter(mutableListOf()) { agent ->
            // Navigate to AgentDetailFragment when item is clicked
            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fragmentContainer,
                    AgentDetailFragment.newInstance(agent)
                )
                .addToBackStack(null) // Add transaction to back stack for back navigation
                .commit()
        }

        // Set layout manager and adapter to RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // Fetch agent data from API
        loadAgents()
    }

    /**
     * Fetch agent data from Valorant API using coroutine
     * Update adapter with fetched data on success, print error on failure
     */
    private fun loadAgents() {
        // Use lifecycleScope to handle coroutine with fragment lifecycle
        lifecycleScope.launch {
            try {
                // Get agent list from API
                val response = RetrofitClient.api.getAgents()
                // Update adapter with new data
                adapter.updateData(response.data)
            } catch (e: Exception) {
                // Print error stack trace if API call fails
                e.printStackTrace()
            }
        }
    }
}