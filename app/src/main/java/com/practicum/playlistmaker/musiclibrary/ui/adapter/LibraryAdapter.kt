package com.practicum.playlistmaker.musiclibrary.ui.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.practicum.playlistmaker.musiclibrary.ui.fragment.FavoritesFragment
import com.practicum.playlistmaker.musiclibrary.ui.fragment.PlaylistFragment

class LibraryAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> FavoritesFragment.newInstance()
            else -> PlaylistFragment.newInstance()
        }
    }
}
