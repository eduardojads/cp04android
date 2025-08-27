package com.example.rm550122_rm99645_cp_lista_mod_a.ui.form

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.rm550122_rm99645_cp_lista_mod_a.R
import com.example.rm550122_rm99645_cp_lista_mod_a.data.model.Produto
import com.example.rm550122_rm99645_cp_lista_mod_a.databinding.ActivityFormBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FormActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }
    private lateinit var binding: ActivityFormBinding
    private val vm: FormViewModel by viewModels()
    private var editingId: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSalvar.setOnClickListener {
            val produto = Produto(
                id = editingId,
                name = binding.inputProduto.text.toString().trim(),
                description = binding.inputDescricao.text.toString().trim(),
                price = binding.inputPreco.text.toString().toDouble(),
                inStock = binding.cbDisponibilidade.isChecked
            )
            if (editingId != null) {
                vm.atualizar(editingId!!, produto)
            } else {
                vm.salvar(produto)
            }
        }
        observe()
    }
    private fun observe() {
        lifecycleScope.launch {
            vm.state.collectLatest { state ->
                when (state) {
                    is FormState.Idle -> {}
                    is FormState.Loading -> { /* opcional:mostrar progress */ }
                    is FormState.Success -> {
                        val data = state.produto

                        binding.inputProduto.setText(data.name)

                        binding.inputDescricao.setText(data.description)

                        binding.inputPreco.setText(data.price.toString())
                        binding.cbDisponibilidade.text = data.inStock.toString()
                    }
                    is FormState.Saved -> {
                        Toast.makeText(this@FormActivity,
                            "Salvo com sucesso", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    is FormState.Error -> {
                        Toast.makeText(this@FormActivity,
                            state.mensagem, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}