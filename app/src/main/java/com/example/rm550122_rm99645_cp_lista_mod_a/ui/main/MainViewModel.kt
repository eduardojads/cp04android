package com.example.rm550122_rm99645_cp_lista_mod_a.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rm550122_rm99645_cp_lista_mod_a.data.ProdutoRepository
import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val produtos: List<Produto>) :
        UiState()
    data class Error(val mensagem: String) : UiState()
}



class MainViewModel(private val repo: ProdutoRepository = ProdutoRepository()) : ViewModel() {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state
    init { loadProducts() }

    fun loadProducts() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.getAll()
                if (resp.isSuccessful) {
                    _state.value = UiState.Success(resp.body()
                        ?: emptyList())
                } else {
                    _state.value = UiState.Error("Erro:${resp.code()}")
                }
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Erro desconhecido")
            }
        }
    }
    fun deleteProducts(id: String) {
        viewModelScope.launch {
            try {
                val resp = repo.delete(id)
                if (resp.isSuccessful) loadProducts()
                else _state.value = UiState.Error("Erro ao deletar: ${resp.code()}")
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Erro desconhecido")

            }

        }

    }
}