package com.practicum.playlistmaker.di

import com.practicum.playlistmaker.main.ui.view_model.MainViewModel
import com.practicum.playlistmaker.musiclibrary.ui.fragment.FavoritesFragment
import com.practicum.playlistmaker.musiclibrary.ui.fragment.PlaylistFragment
import com.practicum.playlistmaker.musiclibrary.ui.view_model.FavoritesViewModel
import com.practicum.playlistmaker.musiclibrary.ui.view_model.MusicViewModel
import com.practicum.playlistmaker.musiclibrary.ui.view_model.PlaylistViewModel
import com.practicum.playlistmaker.player.ui.view_model.PlayerViewModel
import com.practicum.playlistmaker.search.ui.view_model.SearchViewModel
import com.practicum.playlistmaker.settings.ui.view_model.SettingsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {

    viewModel {
        MainViewModel()
    }

    viewModel {
        SearchViewModel(
            tracksInteractor = get(),
            historyInteractor = get()
        )
    }

    viewModel { parameters ->
        PlayerViewModel(
            playerInteractor = get(),
            url = parameters.get()
        )
    }

    viewModel {
        SettingsViewModel(
            sharingInteractor = get(),
            settingsInteractor = get()
        )
    }

    viewModel{
        FavoritesViewModel()
    }

    viewModel{
        PlaylistViewModel()
    }

    viewModel{
        MusicViewModel()
    }
}