package com.example.rm550122_rm99645_cp_lista_mod_a.data.api

import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("api/products")
    suspend fun getProdutos(): Response<List<Produto>>

    @POST("api/products")
    suspend fun criarProduto(@Body address: Produto): Response<Produto>

    @PUT("api/products/{id}")
    suspend fun atualizarProduto(@Path("id") id: String, @Body address: Produto): Response<Produto>

    @DELETE("api/products/{id}")
    suspend fun deletarProduto(@Path("id") id: String): Response<Unit>
}
