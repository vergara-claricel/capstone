package com.example.eskolartest

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

class InitializeDb {

    fun initializeDb(): SupabaseClient{
        val supabase = createSupabaseClient(
            supabaseUrl = "https://yaksrweqnidfpvceoqzo.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Inlha3Nyd2VxbmlkZnB2Y2VvcXpvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzcxMDExNjQsImV4cCI6MjA5MjY3NzE2NH0.4plszgqUCsgkjQBmIqU1cjWZJzCZIeXD9H0mwtsd4W8" ) {
            install(Postgrest)
            install(Auth)
        }
        return supabase
    }
}