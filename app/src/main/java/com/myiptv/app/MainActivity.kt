package com.myiptv.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : AppCompatActivity() {

    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val playerView = PlayerView(this)
        setContentView(playerView)

        val exo = ExoPlayer.Builder(this).build()
        playerView.player = exo
        exo.setMediaItem(
            MediaItem.fromUri("https://test-streams.mux.dev/x36xhzz/x3.m3u8")
        )
        exo.prepare()
        exo.playWhenReady = true
        player = exo
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.release()
        player = null
    }
}
