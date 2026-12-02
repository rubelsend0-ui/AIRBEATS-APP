package com.aurora.music.recognition

interface MusicRecognitionEngine {
    val providerName: String
    suspend fun recognize(audio: AudioSource): RecognitionResult
}
