package com.example.soundwave

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class PlaylistFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_playlist, container, false)

        view.findViewById<View>(R.id.ivBack)?.setOnClickListener { parentFragmentManager.popBackStack() }
        view.findViewById<View>(R.id.ivSearchPlaylist)?.setOnClickListener {
            startActivity(android.content.Intent(requireContext(), SearchActivity::class.java))
        }

        val hitsContainer = view.findViewById<LinearLayout>(R.id.hitsContainer)
        val songs = listOf(
            Song("Opening", "Ed Sheeran", R.drawable.cover1),
            Song("traitor", "Olivia Rodrigo", R.drawable.cover2),
            Song("bad guy", "Billie Eilish", R.drawable.cover3),
            Song("Taste", "Sabrina Carpenter", R.drawable.cover4),
            Song("Starboy", "The Weeknd", R.drawable.cover5),
            Song("Kill Bill", "SZA", R.drawable.cover6),
            Song("Peaches", "Justin Bieber", R.drawable.cover7),
            Song("Sorry", "Justin Bieber", R.drawable.cover8)
        )

        val itemInflater = LayoutInflater.from(requireContext())
        songs.forEachIndexed { index, song ->
            val item = itemInflater.inflate(R.layout.item_today_hit, hitsContainer, false)
            item.findViewById<ImageView>(R.id.ivCover).setImageResource(song.coverRes)
            item.findViewById<TextView>(R.id.tvTitle).text = song.title
            item.findViewById<TextView>(R.id.tvArtist).text = song.artist
            if (index == 0) {
                item.setOnClickListener {
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, PlaylistDetailFragment.newInstance(song.title, song.artist, song.coverRes))
                        .addToBackStack(null)
                        .commit()
                }
            }
            hitsContainer.addView(item)
        }

        // Adjust playlist big images size to ~75% of screen width while keeping aspect ratio
        view.post {
            val screenWidth = resources.displayMetrics.widthPixels
            val targetWidth = (screenWidth * 0.75f).toInt()
            listOf(R.id.playlistImage1, R.id.playlistImage2).forEach { id ->
                view.findViewById<ImageView>(id)?.let { img ->
                    val params = img.layoutParams
                    params.width = targetWidth
                    params.height = ViewGroup.LayoutParams.WRAP_CONTENT
                    img.layoutParams = params
                }
            }
        }

        return view
    }

    data class Song(val title: String, val artist: String, val coverRes: Int)
}
