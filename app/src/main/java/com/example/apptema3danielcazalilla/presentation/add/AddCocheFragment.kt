package com.example.apptema3danielcazalilla.presentation.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.apptema3danielcazalilla.databinding.ActivityAddCocheBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddCocheFragment : Fragment() {

    private var _binding: ActivityAddCocheBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AddCocheViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ActivityAddCocheBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGuardar.setOnClickListener {
            viewModel.save(
                binding.etTitulo.text.toString(),
                binding.etDescripcion.text.toString(),
                binding.etImagen.text.toString()
            )
        }

        viewModel.addResult.observe(viewLifecycleOwner) { result ->
            if (result.success) {
                findNavController().popBackStack()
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
