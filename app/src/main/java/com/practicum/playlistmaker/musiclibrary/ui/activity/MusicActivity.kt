package com.practicum.playlistmaker.musiclibrary.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.musiclibrary.ui.adapter.LibraryAdapter

class MusicActivity : AppCompatActivity() {
    private lateinit var tabMediator: TabLayoutMediator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_music)
        val toolbar = findViewById<MaterialToolbar>(R.id.search_toolbar)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        viewPager.adapter = LibraryAdapter(this)

        tabMediator = TabLayoutMediator(tabLayout, viewPager){
            tab,position -> when(position){
                0-> tab.text = getString(R.string.favorites_tracks)
                1->tab.text = getString(R.string.playlists)

            }
        }
        tabMediator.attach()
    }

    override fun onDestroy() {
        super.onDestroy()
        tabMediator.detach()
    }
}