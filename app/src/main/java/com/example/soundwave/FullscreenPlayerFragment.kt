package com.example.soundwave

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment

class FullscreenPlayerFragment : Fragment() {

    private var isPlaying = false
    private var isFavorite = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_fullscreen_player, container, false)

        val title = arguments?.getString(ARG_TITLE) ?: "Opening"
        val artist = arguments?.getString(ARG_ARTIST) ?: "Ed Sheeran"
        val albumCoverRes = arguments?.getInt(ARG_ALBUM_COVER_RES, R.drawable.player) ?: R.drawable.player

        view.findViewById<TextView>(R.id.tvPlayerTitle)?.text = title
        view.findViewById<TextView>(R.id.tvPlayerArtist)?.text = artist

        // Set album cover as background
        val albumBackground = view.findViewById<ImageView>(R.id.ivAlbumBackground)
        albumBackground?.setImageResource(albumCoverRes)

        // Control buttons
        val playPauseBtn = view.findViewById<ImageView>(R.id.btnPlayPause)
        val starBtn = view.findViewById<ImageView>(R.id.btnStar)

        view.findViewById<View>(R.id.ivPlayerBack)?.setOnClickListener { 
            showSystemUI()
            (activity as? MainActivity)?.showBottomNav()
            parentFragmentManager.popBackStack() 
        }

        playPauseBtn?.setOnClickListener {
            isPlaying = !isPlaying
            playPauseBtn.setImageResource(
                if (isPlaying) R.drawable.ic_pause else R.drawable.ic_play
            )
        }

        starBtn?.setOnClickListener {
            isFavorite = !isFavorite
            starBtn.setImageResource(
                if (isFavorite) R.drawable.ic_star_filled else R.drawable.ic_star
            )
            starBtn.setColorFilter(
                if (isFavorite) resources.getColor(R.color.primary_color, null) 
                else resources.getColor(android.R.color.white, null)
            )
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    hideSystemUI()
    (activity as? MainActivity)?.hideBottomNav()
    }

    override fun onResume() {
        super.onResume()
    hideSystemUI()
    (activity as? MainActivity)?.hideBottomNav()
    }

    override fun onPause() {
        super.onPause()
    showSystemUI()
    (activity as? MainActivity)?.showBottomNav()
    }

    private fun hideSystemUI() {
        activity?.window?.let { window ->
            WindowCompat.setDecorFitsSystemWindows(window, false)
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.let { controller ->
                    controller.hide(WindowInsets.Type.navigationBars())
                    controller.hide(WindowInsets.Type.statusBars())
                    controller.systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                }
            } else {
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = (
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    or View.SYSTEM_UI_FLAG_FULLSCREEN
                )
            }
        }
    }

    private fun showSystemUI() {
        activity?.window?.let { window ->
            WindowCompat.setDecorFitsSystemWindows(window, true)
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.insetsController?.show(WindowInsets.Type.systemBars())
            } else {
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
            }
        }
    }

    companion object {
        private const val ARG_TITLE = "arg_title"
        private const val ARG_ARTIST = "arg_artist"
        private const val ARG_ALBUM_COVER_RES = "arg_album_cover_res"

        fun newInstance(title: String, artist: String, albumCoverRes: Int = R.drawable.player): FullscreenPlayerFragment =
            FullscreenPlayerFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                    putString(ARG_ARTIST, artist)
                    putInt(ARG_ALBUM_COVER_RES, albumCoverRes)
                }
            }
    }
}
