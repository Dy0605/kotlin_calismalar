package com.example.odevcalisma

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import com.example.odevcalisma.databinding.FragmentYBinding
import com.google.android.material.snackbar.Snackbar

class YFragment : Fragment() {
    private lateinit var binding: FragmentYBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentYBinding.inflate(inflater, container, false)

        val backPress = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                Snackbar.make(binding.root, "Geri dönmek istiyor musun?", Snackbar.LENGTH_LONG)
                    .setAction("evet"){
                        findNavController().popBackStack(R.id.anasayfaFragment,false)
                    }
                    .show()
            }

        }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, backPress)
        return binding.root
    }
}