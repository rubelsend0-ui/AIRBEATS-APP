package com.aurora.music.usecases

import com.aurora.music.providers.ProviderSong
import com.aurora.music.songs.IdentifiedSong

sealed class IdentificationOutcome {
    data class Success(
        val song: IdentifiedSong,
        val airBeatsMatch: ProviderSong?,
        val candidates: List<ProviderSong> = emptyList()
    ) : IdentificationOutcome()

    data object NoMusicFound : IdentificationOutcome()
    data object NoAudio : IdentificationOutcome()
    data class UnsupportedMedia(val reason: String) : IdentificationOutcome()
    data class IsUrlOnly(val url: String) : IdentificationOutcome()
    data object NetworkError : IdentificationOutcome()
    data class Error(val message: String) : IdentificationOutcome()
}
