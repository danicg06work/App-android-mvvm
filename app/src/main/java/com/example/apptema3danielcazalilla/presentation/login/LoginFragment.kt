package com.example.apptema3danielcazalilla.presentation.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.apptema3danielcazalilla.R
import com.example.apptema3danielcazalilla.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonAceptar.setOnClickListener {
            viewModel.login(
                binding.usuario.text.toString(),
                binding.contrasena.text.toString()
            )
        }

        viewModel.loginResult.observe(viewLifecycleOwner) { result ->
            if (result.success) {
                findNavController().navigate(R.id.action_loginFragment_to_cochesFragment)
            } else if (!result.errorMessage.isNullOrBlank()) {
                Toast.makeText(requireContext(), result.errorMessage, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
