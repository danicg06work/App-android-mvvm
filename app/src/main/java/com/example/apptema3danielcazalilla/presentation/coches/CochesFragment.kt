package com.example.apptema3danielcazalilla.presentation.coches

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apptema3danielcazalilla.R
import com.example.apptema3danielcazalilla.databinding.TiendaBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CochesFragment : Fragment() {

    private var _binding: TiendaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CochesViewModel by viewModels()
    private lateinit var adapter: CocheAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = TiendaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = CocheAdapter(
            onEdit = { coche ->
                val bundle = Bundle().apply {
                    putLong("id", coche.id)
                    putString("titulo", coche.titulo)
                    putString("descripcion", coche.descripcion)
                    putString("imagen", coche.imagenUrl)
                }
                findNavController().navigate(
                    R.id.action_cochesFragment_to_editCocheFragment,
                    bundle
                )
            },
            onDelete = { coche ->
                viewModel.removeCoche(coche.id)
            },
            onDetails = { coche ->
                val bundle = Bundle().apply {
                    putString("titulo", coche.titulo)
                    putString("descripcion", coche.descripcion)
                    putString("imagen", coche.imagenUrl)
                }
                findNavController().navigate(
                    R.id.action_cochesFragment_to_detalleCocheFragment,
                    bundle
                )
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_cochesFragment_to_addCocheFragment)
        }

        viewModel.coches.observe(viewLifecycleOwner) { coches ->
            adapter.submitList(coches)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
