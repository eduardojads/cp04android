package com.example.rm550122_rm99645_cp_lista_mod_a.data.model

data class Produto (
    val id: String? = null,
    val name: String,
    val description: String,
    val price: Double?,
    val inStock: Boolean
)