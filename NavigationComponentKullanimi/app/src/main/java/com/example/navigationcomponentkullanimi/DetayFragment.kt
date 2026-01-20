package com.example.navigationcomponentkullanimi

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.navigationcomponentkullanimi.databinding.FragmentDetayBinding
import com.google.android.material.snackbar.Snackbar

class DetayFragment : Fragment() {
    private lateinit var binding: FragmentDetayBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentDetayBinding.inflate(inflater, container, false)

        // Argümanları (verileri) Safe Args ile alma
        val bundle: DetayFragmentArgs by navArgs()

        val gelenAd = bundle.ad
        val gelenYas = bundle.yas
        val gelenBoy = bundle.boy
        val gelenBekar = bundle.bekar
        val urunId = bundle.urun.id
        val urunAdi = bundle.urun.adi

        // Verileri ekranda gösterme
        binding.textViewBilgi.text = "$urunAdi - $urunId\n$gelenAd - $gelenYas\n$gelenBoy\nBekar mı: $gelenBekar"

        val backPress = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                Snackbar.make(binding.textViewBilgi, "Geri dönmek istiyor musun?", Snackbar.LENGTH_LONG)
                    .setAction("Evet") {
                        // Döngüye girmemek için bu kuralı devredışı bırakıyoruz
                        isEnabled = false
                        // Ve sisteme normal geri gitmesini söylüyoruz
                        requireActivity().onBackPressedDispatcher.onBackPressed()
                    }
                    .show()
            }
        }

        // Bu kuralı (callback) sisteme tanıtıyoruz
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, backPress)

        return binding.root
    }
}
