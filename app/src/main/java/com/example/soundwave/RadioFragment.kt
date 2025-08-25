package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.content.Intent

class RadioFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_radio, container, false)
        view.findViewById<View>(R.id.ivSearch)?.setOnClickListener {
            startActivity(Intent(requireContext(), SearchActivity::class.java))
        }
        return view
    }
}
