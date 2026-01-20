package com.example.odevcalisma

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import com.example.odevcalisma.databinding.FragmentXBinding

class XFragment : Fragment() {
    private lateinit var binding: FragmentXBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentXBinding.inflate(inflater, container, false)

        binding.buttonYyeGecisX.setOnClickListener {
            it.findNavController().navigate(R.id.sayfaYyeGecisX)
        }

        return binding.root
    }
}