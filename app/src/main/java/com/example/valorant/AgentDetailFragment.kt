package com.example.valorant

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.valorant.data.Agent

/**
 * Fragment for displaying detailed information of a Valorant Agent
 * Shows agent name, description, portrait and a link to Valorant official site
 */
class AgentDetailFragment : Fragment(R.layout.fragment_agent_detail) {

    /**
     * Initialize view components and bind Agent data after view creation
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Get Agent object from arguments (return if null)
        val agent = requireArguments().getSerializable("agent") as? Agent
            ?: return

        // Bind agent name and description to TextViews
        view.findViewById<TextView>(R.id.txtName).text = agent.displayName
        view.findViewById<TextView>(R.id.txtDesc).text = agent.description

        // Load agent full portrait image using Glide
        Glide.with(this)
            .load(agent.fullPortrait)
            .into(view.findViewById<ImageView>(R.id.imgPortrait))

        // Set click listener for link button to open Valorant official site
        view.findViewById<Button>(R.id.btnLink).setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://playvalorant.com")
            )
            startActivity(intent)
        }
    }

    /**
     * Companion object to create Fragment instance with Agent data
     * @param agent Agent object to display in detail
     * @return AgentDetailFragment instance with arguments
     */
    companion object {
        fun newInstance(agent: Agent) = AgentDetailFragment().apply {
            arguments = Bundle().apply {
                putSerializable("agent", agent) // Pass Agent via Bundle
            }
        }
    }
}