package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.content.Intent
import androidx.fragment.app.commit

class LibraryFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_library, container, false)
        view.findViewById<View>(R.id.ivSearchLibrary)?.setOnClickListener {
            startActivity(Intent(requireContext(), SearchActivity::class.java))
        }
        view.findViewById<View>(R.id.rowPlaylists)?.setOnClickListener { openPlaylists() }
        view.findViewById<View>(R.id.ivPlaylistArrow)?.setOnClickListener { openPlaylists() }
        return view
    }

    private fun openPlaylists() {
        parentFragmentManager.commit {
            setReorderingAllowed(true)
            addToBackStack(null)
            replace(R.id.fragmentContainer, PlaylistFragment())
        }
    }
}
