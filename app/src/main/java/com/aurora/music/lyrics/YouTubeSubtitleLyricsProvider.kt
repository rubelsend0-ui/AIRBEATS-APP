package com.aurora.music.lyrics

import android.content.Context
import com.aurora.music.constants.EnableYouTubeSubtitleLyricsKey
import com.aurora.music.innertube.YouTube
import com.aurora.music.utils.dataStore
import com.aurora.music.utils.get

object YouTubeSubtitleLyricsProvider : LyricsProvider {
    override val name = "YouTube Subtitle"

    override fun isEnabled(context: Context) = context.dataStore[EnableYouTubeSubtitleLyricsKey] ?: true

    override suspend fun getLyrics(
        id: String,
        title: String,
        artist: String,
        duration: Int,
    ): Result<String> = YouTube.transcript(id)
}
