package com.example.widgetskullanimi

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.widgetskullanimi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        binding.buttonOku.setOnClickListener {
            val veri = binding.editTextGirdi.text.toString()
            binding.textViewSonuc.text = veri
        }

        binding.buttonResim1.setOnClickListener {
            binding.resim.setImageResource(R.drawable.mutlu_resim)
        }

        binding.buttonResim2.setOnClickListener {
            binding.resim.setImageResource(
                resources.getIdentifier(
                    "mutsuz_resim",
                    "drawable",
                    packageName
                )
            )

        }

        binding.switch1.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Log.e("durum", "açık")
            } else {
                Log.e("durum", "kapalı")
            }
        }

        binding.toggleButton.addOnButtonCheckedListener { _, checkedId, isChecked ->
            val secilenButton = findViewById<Button>(binding.toggleButton.checkedButtonId)
            val buttonYazi = secilenButton.text.toString()
            Log.e("durum", buttonYazi)
        }

        binding.buttonGNder.setOnClickListener {
            Log.e("gönder", "Switch Durumu: ${binding.switch1.isChecked}")
            val secilenButton = findViewById<Button>(binding.toggleButton.checkedButtonId)
            val buttonYazi = secilenButton.text.toString()
            Log.e("durum", buttonYazi)
        }
    }
}