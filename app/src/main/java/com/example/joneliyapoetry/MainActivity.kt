package com.example.joneliyapoetry

import android.media.MediaPlayer
import android.os.Bundle
import android.provider.MediaStore.Audio.Media
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.joneliyapoetry.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var isSongEnd = false
    lateinit var ghazals : MediaPlayer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ghazals = MediaPlayer.create(this,R.raw.ghazal1)
        var selectedGhazal : MediaPlayer
        var listofGhazals = mutableListOf(
            R.raw.ghazal1,
            R.raw.joneliya2,
            R.raw.joneliya3,
            R.raw.joneliya4,
            R.raw.ghazal5,
            R.raw.ghazal6,
            R.raw.ghazal7,
            R.raw.ghazal8,
            R.raw.ghazal9,
            R.raw.ghazal10
        )


        binding.spinner.onItemSelectedListener = object : OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {

                when(binding.spinner.selectedItemPosition) {
                    1 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[0])
                    2 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[1])
                    3 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[2])
                    4 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[3])
                    5 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[4])
                    6 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[5])
                    7 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[6])
                    8 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[7])
                    9 -> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[8])
                    10-> ghazals = MediaPlayer.create(this@MainActivity, listofGhazals[9])
                }
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {

            }
        }

        ghazals.setOnCompletionListener {
            Toast.makeText(this,"Ghazal Khatam",Toast.LENGTH_SHORT).show()
        }

        binding.play.setOnClickListener {
            if (binding.spinner.selectedItemPosition == 0)
            {
                Toast.makeText(this,"Please Select the Ghazal",Toast.LENGTH_SHORT).show()
            }
            else
            {
                isSongEnd = true
                ghazals.start()
                binding.spinner.isEnabled = false
            }
        }
        binding.stop.setOnClickListener {
            if (ghazals.isPlaying)
            {
                ghazals.pause()
            }
        }
        binding.reset.setOnClickListener {
            if (isSongEnd)
            {
                ghazals.reset()
                ghazals.release()
                var index = binding.spinner.selectedItemPosition - 1
                ghazals = MediaPlayer.create(this,listofGhazals[index])
                binding.spinner.isEnabled = true
                isSongEnd = false
            }
        }
    }
}