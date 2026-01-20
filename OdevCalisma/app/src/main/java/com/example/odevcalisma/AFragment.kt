package com.example.odevcalisma

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.findNavController
import com.example.odevcalisma.databinding.FragmentABinding


class AFragment : Fragment() {
    private lateinit var binding: FragmentABinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentABinding.inflate(inflater, container, false)

        binding.buttonByeGit.setOnClickListener {
            it.findNavController().navigate(R.id.sayfaByeGecis)
        }
        return binding.root
    }


}