package com.example.rm550122_rm99645_cp_lista_mod_a.data

import com.example.rm550122_rm99645_cp_lista_mod_a.data.api.RetrofitClient
import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import retrofit2.Response

class ProdutoRepository {
    private val api = RetrofitClient.instance
    suspend fun getAll(): Response<List<Produto>> =
        api.getProdutos()
    suspend fun create(produto: Produto): Response<Produto> =
        api.criarProduto(produto)
    suspend fun update(id: String, produto: Produto):
            Response<Produto> = api.atualizarProduto(id, produto)
    suspend fun delete(id: String): Response<Unit> =
        api.deletarProduto(id)
}