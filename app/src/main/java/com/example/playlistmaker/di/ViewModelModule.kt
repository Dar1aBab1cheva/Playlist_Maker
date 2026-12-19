package com.example.playlistmaker.di

import com.example.playlistmaker.media.ui.view_model.FavoritesViewModel
import com.example.playlistmaker.media.ui.view_model.PlaylistsViewModel
import com.example.playlistmaker.player.ui.view_model.PlayerViewModel
import com.example.playlistmaker.search.ui.view_model.SearchViewModel
import com.example.playlistmaker.settings.ui.view_model.SettingsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        SettingsViewModel(get(), get())
    }

    viewModel {
        SearchViewModel(get())
    }

    viewModel { (track: com.example.playlistmaker.search.domain.models.Track) ->
        PlayerViewModel(track, get())
    }

    // Новые ViewModel для экрана "Медиатека"
    viewModel {
        PlaylistsViewModel()
    }

    viewModel {
        FavoritesViewModel()
    }
}