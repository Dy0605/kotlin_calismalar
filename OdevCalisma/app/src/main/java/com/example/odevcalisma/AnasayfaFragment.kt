package com.example.odevcalisma

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import com.example.odevcalisma.databinding.FragmentAnasayfaBinding

class AnasayfaFragment : Fragment() {
    private lateinit var binding: FragmentAnasayfaBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentAnasayfaBinding.inflate(inflater, container, false)

        binding.buttonAyaGit.setOnClickListener {
            it.findNavController().navigate(R.id.sayfayAGecis)
        }

        binding.buttonXeGit.setOnClickListener {
            it.findNavController().navigate(R.id.sayfaXeGecis)
        }

        return binding.root
    }




}