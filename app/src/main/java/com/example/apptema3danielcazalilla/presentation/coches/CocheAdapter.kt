package com.example.apptema3danielcazalilla.presentation.coches

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apptema3danielcazalilla.R
import com.example.apptema3danielcazalilla.domain.model.Coche
import com.google.android.material.button.MaterialButton

class CocheAdapter(
    private val onEdit: (Coche) -> Unit,
    private val onDelete: (Coche) -> Unit,
    private val onDetails: (Coche) -> Unit
) : ListAdapter<Coche, CocheAdapter.ViewHolder>(DiffCallback()) {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val descripcion: TextView = itemView.findViewById(R.id.txtDescripcion)
        val imagen: ImageView = itemView.findViewById(R.id.imgFoto)
        val btnEliminar: MaterialButton = itemView.findViewById(R.id.btnEliminar)
        val btnEditar: MaterialButton = itemView.findViewById(R.id.btnEditar)
        val btnDetalles: MaterialButton = itemView.findViewById(R.id.btnDetalles)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)

        holder.titulo.text = item.titulo
        holder.descripcion.text = item.descripcion

        Glide.with(holder.itemView.context)
            .load(item.imagenUrl)
            .into(holder.imagen)

        holder.btnEliminar.setOnClickListener {
            onDelete(item)
        }

        holder.btnEditar.setOnClickListener {
            onEdit(item)
        }

        holder.btnDetalles.setOnClickListener {
            onDetails(item)
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<Coche>() {
        override fun areItemsTheSame(oldItem: Coche, newItem: Coche): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Coche, newItem: Coche): Boolean {
            return oldItem == newItem
        }
    }
}
