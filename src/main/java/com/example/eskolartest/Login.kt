package com.example.eskolartest

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.eskolartest.databinding.FragmentLoginBinding
import com.example.eskolartest.InitializeDb
import kotlinx.coroutines.launch
import com.example.eskolartest.Functions
import data.Users
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.realtime.Column

class Login : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    val functions = Functions()
    val db = InitializeDb().initializeDb()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // animation start
        binding.login.post {
            binding.login.transitionToEnd()
        }

        // login logic
        binding.loginBtn.setOnClickListener {

            val username = binding.username.text.toString()
            val password = binding.password.text.toString()

            lifecycleScope.launch {
                // get all from users tb
                val users = db.from("users")
                    .select()
                    .decodeList<Users>()
                // find user
                val user = users.firstOrNull {
                    it.username == username && it.password == password
                }

                if(user != null){
                    // role based access UI nav
                    if (user?.role == "scholar") {
                        Toast.makeText(requireContext(), "yay!! login success", Toast.LENGTH_SHORT).show()
                        findNavController().navigate(R.id.action_login_to_scholarHome)

                    } else if(user?.role == "officer") {
                        // store userid of officer for retrieval in qr scan
                        val sharedPref = requireContext().getSharedPreferences("user_session", 0)
                        sharedPref.edit().apply {
                            putString("user_id", user.id.toString())
                            apply()
                        }
                        findNavController().navigate(R.id.action_login_to_officerHome)
                    }
                } else {
                    Toast.makeText(requireContext(), "Invalid credentials", Toast.LENGTH_SHORT).show()
                }

            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}