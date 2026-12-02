package com.aurora.music.lyrics

import android.content.Context
import com.aurora.music.lrclib.LrcLib
import com.aurora.music.constants.EnableLrcLibKey
import com.aurora.music.utils.dataStore
import com.aurora.music.utils.get

object LrcLibLyricsProvider : LyricsProvider {
    override val name = "LrcLib"

    override fun isEnabled(context: Context): Boolean = context.dataStore[EnableLrcLibKey] ?: true

    override suspend fun getLyrics(
        id: String,
        title: String,
        artist: String,
        duration: Int,
    ): Result<String> = LrcLib.getLyrics(title, artist, duration)

    override suspend fun getAllLyrics(
        id: String,
        title: String,
        artist: String,
        duration: Int,
        callback: (String) -> Unit,
    ) {
        runCatching {
            LrcLib.getAllLyrics(title, artist, duration, null, callback)
        }
    }
}
