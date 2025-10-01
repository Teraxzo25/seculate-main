package com.seculate.seculate

import android.content.res.Resources
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.seculate.seculate.adapter.ViewPagerAdapter
import com.seculate.seculate.databinding.FragmentOnboardingScreenBinding


class OnboardingScreen : Fragment() {
    private var _binding: FragmentOnboardingScreenBinding? = null
    private val binding get() = _binding!!

    // Define your drawable resources, perhaps in an array for easier management


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentOnboardingScreenBinding.inflate(inflater, container, false)

        binding.login.setOnClickListener {
            findNavController().navigate(R.id.action_onboardingScreen_to_logIn)
        }
        binding.getStarted.setOnClickListener {
            Toast.makeText(requireContext(), "Still Under Production", Toast.LENGTH_SHORT).show()

        }

        val fragmentList = arrayListOf<Fragment>(
            FrameOne(),
            FrameTwo(),
            FrameThree(),
            FrameFour(),
        )
        val adapter = ViewPagerAdapter(
            fragmentList,
            childFragmentManager, // Use childFragmentManager
            lifecycle
        )
        binding.viewPager.adapter = adapter
        binding.dotsIndicator.attachTo(binding.viewPager)

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            // You could customize tabs here if needed
        }.attach()

        // Set initial image if viewPager doesn't immediately call onPageSelected for position 0
        // Or if you want to be certain about the initial state.
        // If onPageSelected is reliably called for position 0 on init, this might be redundant.

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                when (position) {
                    0 -> {
                        binding.textView.text = getString(R.string.title_onboarding_1)
                        binding.textView2.text = getString(R.string.description_onboarding_1)

                    }

                    1 -> {
                        binding.textView.text = getString(R.string.title_onboarding_2)
                        binding.textView2.text = getString(R.string.description_onboarding_2)

                    }

                    2 -> {
                        binding.textView.text = getString(R.string.title_onboarding_3)
                        binding.textView2.text = getString(R.string.description_onboarding_3)

                    }

                    else -> {
                        binding.textView.text = getString(R.string.title_onboarding_4)
                        binding.textView2.text = getString(R.string.description_onboarding_4)
                    }
                }

            }
        })
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


    }

    companion object {
        const val MAX_STEP = 4
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Important to prevent memory leaks with ViewBinding in Fragments
        _binding = null
    }
}