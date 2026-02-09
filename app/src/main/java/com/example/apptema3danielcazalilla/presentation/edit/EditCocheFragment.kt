package com.example.apptema3danielcazalilla.presentation.edit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.apptema3danielcazalilla.databinding.ActivityEditCocheBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditCocheFragment : Fragment() {

    private var _binding: ActivityEditCocheBinding? = null
    private val binding get() = _binding!!
    private val viewModel: EditCocheViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ActivityEditCocheBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()
        val id = args.getLong("id")
        binding.etTitulo.setText(args.getString("titulo"))
        binding.etDescripcion.setText(args.getString("descripcion"))
        binding.etImagen.setText(args.getString("imagen"))

        binding.btnGuardar.setOnClickListener {
            viewModel.save(
                id = id,
                titulo = binding.etTitulo.text.toString(),
                descripcion = binding.etDescripcion.text.toString(),
                imagen = binding.etImagen.text.toString()
            )
        }

        viewModel.editResult.observe(viewLifecycleOwner) { result ->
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
