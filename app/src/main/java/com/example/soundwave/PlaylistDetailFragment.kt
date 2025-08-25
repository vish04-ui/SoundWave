package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class PlaylistDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_playlist_detail, container, false)

        val coverRes = arguments?.getInt(ARG_COVER) ?: 0
        val title = arguments?.getString(ARG_TITLE).orEmpty()
        val artist = arguments?.getString(ARG_ARTIST).orEmpty()

        // Set banner to cover more than half screen
        view.post {
            val screenHeight = resources.displayMetrics.heightPixels
            val bannerHeight = (screenHeight * 0.65f).toInt() // 65% of screen
            val banner = view.findViewById<ImageView>(R.id.ivBanner)
            val params = banner.layoutParams
            params.height = bannerHeight
            banner.layoutParams = params
        }

        view.findViewById<ImageView>(R.id.ivBanner)?.apply { 
            if (coverRes != 0) setImageResource(coverRes) 
            else setImageResource(R.drawable.play) // fallback to play.png
        }
        view.findViewById<TextView>(R.id.tvSongTitle)?.text = title
        view.findViewById<TextView>(R.id.tvArtistName)?.text = artist

        view.findViewById<View>(R.id.ivBack)?.setOnClickListener { parentFragmentManager.popBackStack() }

        // Launch fullscreen player when Play button is clicked
        view.findViewById<View>(R.id.btnPlay)?.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FullscreenPlayerFragment.newInstance(title, artist, coverRes))
                .addToBackStack(null)
                .commit()
        }

        // Populate list of tracks (static order per requirements)
        val tracks = listOf(
            "Opening", "traitor", "bad guy", "Taste", "Starboy", "Kill Bill", "Peaches", "Sorry"
        )
        val tracksContainer = view.findViewById<LinearLayout>(R.id.tracksContainer)
        val itemInflater = LayoutInflater.from(requireContext())
        tracks.forEachIndexed { index, name ->
            val trackView = itemInflater.inflate(R.layout.item_detail_track, tracksContainer, false)
            val textView = trackView.findViewById<TextView>(R.id.tvTrackName)
            textView.text = "${index + 1}    $name"
            tracksContainer.addView(trackView)
        }

        return view
    }

    companion object {
        private const val ARG_TITLE = "arg_title"
        private const val ARG_ARTIST = "arg_artist"
        private const val ARG_COVER = "arg_cover"

        fun newInstance(title: String, artist: String, cover: Int): PlaylistDetailFragment =
            PlaylistDetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putString(ARG_ARTIST, artist)
                    putInt(ARG_COVER, cover)
                }
            }
    }
}
