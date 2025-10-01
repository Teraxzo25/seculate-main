package com.seculate.seculate

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.seculate.seculate.databinding.FragmentLogInBinding


class LogIn : Fragment() {
    private var _binding: FragmentLogInBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentLogInBinding.inflate(inflater, container, false)

        binding.passwordEt.filters = arrayOf(InputFilter.LengthFilter(10))

        binding.arrowBack.setOnClickListener {
            findNavController().popBackStack()
        }


        binding.btnLogin.setBackgroundResource(R.drawable.btn_inactive)
        binding.btnLogin.setOnClickListener {
            val userName = binding.emailEt.text?.toString()?.trim() ?: ""
            val password = binding.passwordEt.text?.toString()?.trim() ?: ""


            if (binding.emailEt.text.toString().isEmpty()) {
                binding.email.error = "UserName Cant be Empty"
            }
            if (binding.passwordEt.text.toString().isEmpty()) {

                binding.password.error = "Password fields can not be empty"
            } else {
                navigateToHome()
            }

        }
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {


            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

            }

            override fun afterTextChanged(s: Editable?) {
                if (!Patterns.EMAIL_ADDRESS.matcher(binding.emailEt.text.toString())
                        .matches()
                ) {
                    binding.btnLogin.setBackgroundResource(R.drawable.btn_inactive)
                }
                if (binding.passwordEt.text.toString().isEmpty()) {
                    binding.btnLogin.setBackgroundResource(R.drawable.btn_inactive)
                } else {
                    binding.btnLogin.setBackgroundResource(R.drawable.create_account_bg)

                }

            }


        }

        binding.passwordEt.addTextChangedListener(textWatcher)
        binding.emailEt.addTextChangedListener(textWatcher)
        return binding.root
    }

    private fun navigateToHome() {
        Toast.makeText(requireContext(), "Welcome Back", Toast.LENGTH_SHORT).show()
        val intent = Intent(requireContext(), HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}