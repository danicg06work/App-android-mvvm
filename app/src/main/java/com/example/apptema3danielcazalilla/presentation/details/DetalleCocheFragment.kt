package com.example.apptema3danielcazalilla.presentation.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.apptema3danielcazalilla.databinding.FragmentDetalleCocheBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetalleCocheFragment : Fragment() {

    private var _binding: FragmentDetalleCocheBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleCocheBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()
        val titulo = args.getString("titulo").orEmpty()
        val descripcion = args.getString("descripcion").orEmpty()
        val imagen = args.getString("imagen").orEmpty()

        binding.txtTituloDetalle.text = titulo
        binding.txtDescripcionDetalle.text = descripcion

        if (imagen.isNotBlank()) {
            Glide.with(binding.imgDetalle.context)
                .load(imagen)
                .into(binding.imgDetalle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
