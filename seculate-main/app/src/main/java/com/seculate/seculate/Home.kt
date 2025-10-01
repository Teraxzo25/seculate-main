package com.seculate.seculate

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.seculate.seculate.adapter.ViewPagerAdapter
import com.seculate.seculate.databinding.FragmentHomeBinding


class Home : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val fragmentList = arrayListOf<Fragment>(
            FirstImage(),
            SecondImage(),
            ThirdImage(),
        )
        val adapter = ViewPagerAdapter(
            fragmentList,
            childFragmentManager, // Use childFragmentManager
            lifecycle
        )
        binding.viewpager.adapter = adapter
        binding.dotsIndicator.attachTo(binding.viewpager)
        return binding.root




    }


}