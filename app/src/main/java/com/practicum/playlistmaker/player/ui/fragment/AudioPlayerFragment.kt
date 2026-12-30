package com.practicum.playlistmaker.player.ui.fragment

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.player.ui.PlayerState
import com.practicum.playlistmaker.player.ui.view_model.PlayerViewModel
import com.practicum.playlistmaker.search.domain.model.Track
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf
import java.text.SimpleDateFormat
import java.util.Locale

class AudioPlayerFragment : Fragment(R.layout.activity_audio_player) {

    private var track: Track? = null

    private val viewModel by viewModel<PlayerViewModel> {
        parametersOf(track?.previewUrl.orEmpty())
    }

    private lateinit var playButton: ImageButton
    private lateinit var playBackTime: TextView

    private lateinit var albumGroup: View
    private lateinit var yearGroup: View
    private lateinit var albumValue: TextView
    private lateinit var yearValue: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        track = arguments?.getTrackArg(ARG_TRACK)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val contentLayout = view.findViewById<View>(R.id.player_content)
        val initialBottomPadding = contentLayout.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(view) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            contentLayout.setPadding(
                contentLayout.paddingLeft,
                contentLayout.paddingTop,
                contentLayout.paddingRight,
                initialBottomPadding + systemBars.bottom
            )
            insets
        }

        val toolbar = view.findViewById<Toolbar>(R.id.toolbar)
        val cover = view.findViewById<ImageView>(R.id.cover)
        val trackName = view.findViewById<TextView>(R.id.track_name)
        val artistName = view.findViewById<TextView>(R.id.artist_name)
        val durationValue = view.findViewById<TextView>(R.id.duration_value)
        albumValue = view.findViewById(R.id.album_value)
        albumGroup = view.findViewById(R.id.album_group)
        yearValue = view.findViewById(R.id.year_value)
        yearGroup = view.findViewById(R.id.year_group)
        val genreValue = view.findViewById<TextView>(R.id.genre_value)
        val countryValue = view.findViewById<TextView>(R.id.country_value)
        playButton = view.findViewById(R.id.play_button)
        playBackTime = view.findViewById(R.id.playback_time)

        toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        val currentTrack = track
        if (currentTrack != null) {
            trackName.text = currentTrack.trackName
            artistName.text = currentTrack.artistName
            val millis = currentTrack.trackTimeMillis.toLongOrNull() ?: 0L
            durationValue.text = SimpleDateFormat("mm:ss", Locale.getDefault()).format(millis)

            albumGroup.isVisible = !currentTrack.collectionName.isNullOrEmpty()
            if (albumGroup.isVisible) albumValue.text = currentTrack.collectionName

            val year = currentTrack.getRealeasedDate()
            yearGroup.isVisible = (year != null)
            if (yearGroup.isVisible) yearValue.text = year

            genreValue.text = currentTrack.primaryGenreName
            countryValue.text = currentTrack.country

            val pxRadius = dpToPx(8f, requireContext())
            Glide.with(this)
                .load(currentTrack.getCoverArtwork())
                .placeholder(R.drawable.ic_nothing_found_120)
                .centerCrop()
                .transform(RoundedCorners(pxRadius))
                .into(cover)
        }

        playButton.setOnClickListener {
            viewModel.playbackControl()
        }

        viewModel.playerState.observe(viewLifecycleOwner) { state ->
            renderState(state)
        }
    }

    private fun renderState(state: PlayerState) {
        when (state) {
            is PlayerState.Default -> {
                playButton.isEnabled = false
                playButton.setImageResource(R.drawable.ic_play_button_100_100)
                playBackTime.text = "00:00"
            }
            is PlayerState.Prepared -> {
                playButton.isEnabled = true
                playButton.setImageResource(R.drawable.ic_play_button_100_100)
                playBackTime.text = "00:00"
            }
            is PlayerState.Playing -> {
                playButton.setImageResource(R.drawable.ic_stop_83_83)
            }
            is PlayerState.Paused -> {
                playButton.setImageResource(R.drawable.ic_play_button_100_100)
            }
            is PlayerState.Progress -> {
                playBackTime.text = state.progress
            }
        }
    }

    private fun dpToPx(dp: Float, context: Context): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            context.resources.displayMetrics
        ).toInt()
    }

    override fun onPause() {
        super.onPause()
        viewModel.onPause()
    }

    companion object {
        const val ARG_TRACK = "TRACK"

        fun createArgs(track: Track): Bundle = Bundle().apply {
            putSerializable(ARG_TRACK, track)
        }
    }
}

private fun Bundle.getTrackArg(key: String): Track? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        getSerializable(key, Track::class.java)
    } else {
        getSerializable(key) as? Track
    }
}
