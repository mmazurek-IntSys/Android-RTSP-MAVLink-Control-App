package com.example.webrtc_wireguard

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*
import org.videolan.libvlc.*
import org.videolan.libvlc.util.VLCVideoLayout

class MainActivity : AppCompatActivity() {

    private lateinit var videoLayout: VLCVideoLayout
    private lateinit var btnToggle: Button

    private var libVLC: LibVLC? = null
    private var mediaPlayer: MediaPlayer? = null

    private var controlJob: Job? = null
    private lateinit var mavlinkController: MavlinkController

    private var isControlActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        videoLayout = findViewById(R.id.videoLayout)
        btnToggle = findViewById(R.id.btnToggleControl)

        mavlinkController = MavlinkController("10.0.0.3", 14550)

        setupVLC()
        startVideoStream()

        btnToggle.setOnClickListener {
            toggleControl()
        }
    }

    private fun setupVLC() {
        val options = arrayListOf(
            "--network-caching=0",
            "--clock-jitter=0",
            "--clock-synchro=0"
        )
        libVLC = LibVLC(this, options)
        mediaPlayer = MediaPlayer(libVLC)
        mediaPlayer?.attachViews(videoLayout, null, false, false)
    }

    private fun startVideoStream() {
        val uri = Uri.parse("rtsp://10.0.0.3:8554/stream")
        val media = Media(libVLC, uri)
        media.setHWDecoderEnabled(true, false)
        media.addOption(":network-caching=0")

        mediaPlayer?.media = media
        media.release()
        mediaPlayer?.play()
    }

    private fun toggleControl() {
        isControlActive = !isControlActive

        if (isControlActive) {
            startControlLoop()
            btnToggle.text = "Control: ON"
        } else {
            stopControlLoop()
            btnToggle.text = "Control: OFF"
        }
    }

    private fun startControlLoop() {
        controlJob = CoroutineScope(Dispatchers.IO).launch {
            mavlinkController.startSending()
        }
    }

    private fun stopControlLoop() {
        controlJob?.cancel()
        mavlinkController.stopSending()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopControlLoop()
        mediaPlayer?.release()
        libVLC?.release()
    }
}