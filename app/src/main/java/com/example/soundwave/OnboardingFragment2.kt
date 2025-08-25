package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class OnboardingFragment2 : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_onboarding2, container, false)
        
        val button = view.findViewById<Button>(R.id.btnAction)
        button.setOnClickListener {
            (activity as OnboardingActivity).navigateToNext()
        }
        
        return view
    }
}
