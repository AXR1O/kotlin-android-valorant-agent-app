package com.example.valorant

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.valorant.data.Agent

/**
 * RecyclerView Adapter for displaying Valorant Agent list
 * Handles data binding and click events for agent items
 *
 * @property agents Mutable list of Agent objects to display
 * @property onClick Click listener for agent list items
 */
class AgentAdapter(
    private val agents: MutableList<Agent>,
    private val onClick: (Agent) -> Unit
) : RecyclerView.Adapter<AgentAdapter.AgentViewHolder>() {

    /**
     * Update adapter data and refresh RecyclerView
     * @param newAgents New list of Agent objects to display
     */
    fun updateData(newAgents: List<Agent>) {
        agents.clear()
        agents.addAll(newAgents)
        notifyDataSetChanged()
    }

    /**
     * ViewHolder for agent list item views
     * Holds references to item view components
     */
    class AgentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.txtName) // Agent name TextView
        val icon: ImageView = itemView.findViewById(R.id.imgIcon) // Agent icon ImageView
    }

    /**
     * Inflate agent list item layout and create ViewHolder
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AgentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_agent, parent, false)
        return AgentViewHolder(view)
    }

    /**
     * Bind Agent data to ViewHolder components
     * Set agent name, load icon with Glide, and set click listener
     */
    override fun onBindViewHolder(holder: AgentViewHolder, position: Int) {
        val agent = agents[position]
        holder.name.text = agent.displayName

        // Load agent icon image using Glide
        Glide.with(holder.itemView.context)
            .load(agent.displayIcon)
            .into(holder.icon)

        // Set click listener for list item
        holder.itemView.setOnClickListener {
            onClick(agent)
        }
    }

    /**
     * Return total number of agents in the list
     */
    override fun getItemCount(): Int = agents.size
}