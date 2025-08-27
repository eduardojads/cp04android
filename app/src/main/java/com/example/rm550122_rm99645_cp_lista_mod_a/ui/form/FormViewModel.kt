package com.example.rm550122_rm99645_cp_lista_mod_a.ui.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rm550122_rm99645_cp_lista_mod_a.data.ProdutoRepository
import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class FormState {
    object Idle : FormState()
    object Loading : FormState()
    data class Success(val produto: Produto) : FormState()
    data class Saved(val produto: Produto) : FormState()
    data class Error(val mensagem: String) : FormState()
}

class FormViewModel(private val repo: ProdutoRepository = ProdutoRepository()) : ViewModel() {
    private val _state =
        MutableStateFlow<FormState>(FormState.Idle)
    val state: StateFlow<FormState> = _state

    fun salvar(produto: Produto) {
        _state.value = FormState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.create(produto)
                if (resp.isSuccessful && resp.body() != null) {
                    _state.value =
                        FormState.Saved(resp.body()!!)
                } else {
                    _state.value = FormState.Error("Erro ao salvar: ${resp.code()}")
                }
            } catch (e: Exception) {
                _state.value = FormState.Error(e.message ?:
                "Erro ao salvar")
            }
        }
    }
    fun atualizar(id: String, produto: Produto) {
        _state.value = FormState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.update(id, produto)
                if (resp.isSuccessful && resp.body() != null) {
                    _state.value =
                        FormState.Saved(resp.body()!!)
                } else {
                    _state.value = FormState.Error("Erro ao atualizar: ${resp.code()}")
                }
            } catch (e: Exception) {
                _state.value = FormState.Error(e.message ?:
                "Erro ao atualizar")
            }
        }
    }
}