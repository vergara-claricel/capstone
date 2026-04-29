package com.example.eskolartest.adapters

import android.media.metrics.Event
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.eskolartest.R
import com.google.android.material.card.MaterialCardView
import data.Activities


class EventAdapter(
    private val eventList: MutableList<Activities>,
    private val onClick: (Activities)-> Unit
) : RecyclerView.Adapter<EventAdapter.ActiveEventHolder>() {

    class ActiveEventHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card = itemView.findViewById<MaterialCardView>(R.id.eventCard)
        val txtactivityid: TextView= itemView.findViewById(R.id.tvActivityId)

        val name: TextView = itemView.findViewById(R.id.tvEventName)
        val venue: TextView = itemView.findViewById(R.id.tvVenue)
        val stime: TextView = itemView.findViewById(R.id.tvStartTime)
        val etime: TextView = itemView.findViewById(R.id.tvEndTime)
        val info: TextView = itemView.findViewById(R.id.tvInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActiveEventHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.active_event, parent, false)
        return ActiveEventHolder(view)
    }

    override fun getItemCount(): Int = eventList.size

    override fun onBindViewHolder(holder: ActiveEventHolder, position: Int) {
        val ev = eventList[position]

        holder.name.text = ev.activityname
        holder.txtactivityid.text = ev.activity_id.toString()
        holder.stime.text = ev.start_time
        holder.etime.text = ev.end_time
        holder.venue.text = ev.venue
        holder.info.text = ev.info

        holder.card.setOnClickListener {
            onClick(ev)
        }
    }
}