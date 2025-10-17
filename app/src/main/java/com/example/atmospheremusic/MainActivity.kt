package com.example.atmospheremusic

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.atmospheremusic.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //rain
        binding.rainButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.rain)
            start()
        }

        //forest
        binding.forestButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.forest)
            start()
        }
        //river
        binding.riverButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.river)
            start()
        }
        //wind
        binding.windButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.wind)
            start()
        }
        //storm
        binding.stormButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.storm)
            start()
        }
        //city
        binding.cityButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.city)
            start()
        }
        //bonfire
        binding.bonfireButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.bonfire)
            start()
        }
        //cave
        binding.caveButton.setOnClickListener {
            mediaPlayer= MediaPlayer.create(this, R.raw.cave)
            start()
        }

        binding.cicadaButton.setOnClickListener {
            mediaPlayer = MediaPlayer.create(this, R.raw.cicadas)
            start()
        }


        binding.pauseButton.setOnClickListener {
            mediaPlayer?.reset()
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
    }

    fun start(){
        mediaPlayer?.start()
        mediaPlayer?.isLooping=true
    }
}