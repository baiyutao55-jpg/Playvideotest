package com.example.playvideotest

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         setContentView(R.layout.activity_main)
        val uri=Uri.parse("android.resource://$packageName/${R.raw.video}")
       println("ok")
        val play=findViewById<Button>(R.id.play)
        val pause=findViewById<Button>(R.id.pause)
        val replay=findViewById<Button>(R.id.replay)
       val videoView=findViewById<VideoView>(R.id.videoview)
        videoView.setVideoURI(uri)
        play.setOnClickListener {
            if(!videoView.isPlaying){
                videoView.start()
            }
        }

        pause.setOnClickListener {
            if(videoView.isPlaying){
                videoView.pause()
            }
        }

        replay.setOnClickListener {
            if(videoView.isPlaying){
                videoView.resume()
            }
        }

    }

    override fun onDestroy() {
        val videoView=findViewById<VideoView>(R.id.videoview)
        super.onDestroy()
        videoView.suspend()

    }

}