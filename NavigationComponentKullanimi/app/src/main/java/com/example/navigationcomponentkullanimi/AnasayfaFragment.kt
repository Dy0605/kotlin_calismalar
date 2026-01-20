package com.example.navigationcomponentkullanimi

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import com.example.navigationcomponentkullanimi.databinding.FragmentAnasayfaBinding
import com.google.android.material.snackbar.Snackbar
import androidx.navigation.findNavController


class AnasayfaFragment : Fragment() {
    private lateinit var binding: FragmentAnasayfaBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentAnasayfaBinding.inflate(inflater, container, false)

        binding.buttondetay.setOnClickListener {
            //Snackbar.make(it, "Merhaba", Snackbar.LENGTH_SHORT).show()
            val urun = Urunler(100, "TV")
            val gecis = AnasayfaFragmentDirections.actionAnasayfaFragmentToDetayFragment(urun = urun, ad = "Ahmet", 17, 1.78f, true)
            it.findNavController().navigate(gecis)

        }

        binding.buttonGoster.setOnClickListener {
            it.findNavController().navigate(R.id.bottomSheetGecis)
        }

        return binding.root


    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("yaşam döngüsü", "onCreate çalıştı")
    }

    override fun onPause() {
        super.onPause()
        Log.e("yaşam döngüsü", "onPause çalıştı")
    }

    override fun onResume() {
        super.onResume()
        Log.e("yaşam döngüsü", "onResume çalıştı")
    }


}
