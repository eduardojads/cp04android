package com.example.rm550122_rm99645_cp_lista_mod_a.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import com.example.rm550122_rm99645_cp_lista_mod_a.databinding.ItemProdutoBinding

class MainListAddressAdapter(
    private var items: List<Produto>,
    private val onEdit: (Produto) -> Unit,
    private val onDelete: (Produto) -> Unit) :

    RecyclerView.Adapter<MainListAddressAdapter.AddressViewHolder>() {
    class AddressViewHolder(val binding: ItemProdutoBinding) :
        RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val binding =
            ItemProdutoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AddressViewHolder(binding)
    }
    override fun onBindViewHolder(holder: AddressViewHolder,
                                  position: Int) {
        val item = items[position]
        holder.binding.txtNome.text = "${item.name}"
        holder.binding.txtDesc.text = "${item.description}"
        holder.binding.txtPreco.text = "${item.price}"
        holder.binding.txtDisponibilidade.text = "Disponibilidade: ${item.inStock}"
        holder.binding.btnEdit.setOnClickListener {
            onEdit(item) }
        holder.binding.btnDelete.setOnClickListener {
            onDelete(item) }
    }
    override fun getItemCount() = items.size
    fun updateData(newItems: List<Produto>) {
        items = newItems
        notifyDataSetChanged()
    }
}

