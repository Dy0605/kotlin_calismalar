package com.example.calismayapisi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calismayapisi.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar
import android.content.Intent



class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Kenardan kenara görünümü aktif et
        enableEdgeToEdge()

        // 2. Binding'i başlat
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Sistem çubukları (durum çubuğu ve navigasyon çubuğu) için boşluk ayarı
        // binding.root kullanarak en dıştaki layout'a padding ekliyoruz
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonDetay.setOnClickListener{
           // Snackbar.make(it, "Merhaba", Snackbar.LENGTH_SHORT).show()
           // binding.textView.text = "${binding.textView.text} nasilsin"
           // val intent = Intent(this@MainActivity, DetayActivity::class.java)
           // startActivity(intent)

            val intent = Intent(this@MainActivity, DetayActivity::class.java)
            intent.putExtra("ad", "ahmet")
            intent.putExtra("yas", 23)
            intent.putExtra("boy", 1.78)
            intent.putExtra("bekarMi", true)
            startActivity(intent)


        }

    }
}