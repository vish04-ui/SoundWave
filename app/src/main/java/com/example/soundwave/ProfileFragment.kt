package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.content.Intent

class ProfileFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        view.findViewById<View>(R.id.ivSearchProfile)?.setOnClickListener {
            startActivity(Intent(requireContext(), SearchActivity::class.java))
        }
        // Logout: navigate to LoginActivity clearing back stack
        view.findViewById<View>(R.id.btnLogout)?.setOnClickListener {
            val intent = Intent(requireContext(), LoginActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
            startActivity(intent)
        }
        return view
    }
}
