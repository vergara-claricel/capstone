package com.example.eskolartest

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eskolartest.adapters.EventAdapter
import com.example.eskolartest.databinding.FragmentOfficerHomeBinding
import data.Activities
import androidx.navigation.fragment.findNavController
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch


class OfficerHome : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentOfficerHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    private lateinit var adapter: EventAdapter
    private lateinit var binding: FragmentOfficerHomeBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val db = InitializeDb().initializeDb()

        // Fetch events from DB
       lifecycleScope.launch {
           val events = db.from("activities")
               .select()
               .decodeList<Activities>()

           // Filter only active ones
           val activeEvents = events.filter { it.status == "active" }


           adapter = EventAdapter(activeEvents.toMutableList()){ event->
               val bundle = Bundle().apply {
                   putInt("activity_id", event.activity_id) // send activity id

               }
               findNavController().navigate(R.id.action_officerHome_to_qrScanner, bundle)
           }
           binding.recyclerEvents.layoutManager = LinearLayoutManager(requireContext())
           binding.recyclerEvents.adapter = adapter

       }
    }

}