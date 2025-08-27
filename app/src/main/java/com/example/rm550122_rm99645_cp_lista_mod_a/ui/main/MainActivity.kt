package com.example.rm550122_rm99645_cp_lista_mod_a.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rm550122_rm99645_cp_lista_mod_a.R
import com.example.rm550122_rm99645_cp_lista_mod_a.databinding.ActivityMainBinding
import com.example.rm550122_rm99645_cp_lista_mod_a.ui.adapter.MainListAddressAdapter
import com.example.rm550122_rm99645_cp_lista_mod_a.ui.form.FormActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: MainListAddressAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter = MainListAddressAdapter(
            listOf(),
            onEdit = { address ->
                // abrir formulário em modo edição
                val intent = Intent(this, FormActivity::class.java).apply {
                    //putExtra(FormActivity.EXTRA_ADDRESS_ID, address.id)
                }
                startActivity(intent)
            },
            onDelete = { address ->
                address.id?.let { id ->
                    viewModel.deleteProducts(id) }
            }
        )
        binding.recyclerViewProducts.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewProducts.adapter = adapter
        binding.fabAddProduto.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }
        observeViewModel()
    }
    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.state.collectLatest { state ->
                when (state) {
                    is UiState.Loading -> {
                        // opcional: mostrar loading
                    }
                    is UiState.Success -> {
                        adapter.updateData(state.produtos)
                    }
                    is UiState.Error -> {
                        Toast.makeText(this@MainActivity,
                            state.mensagem, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
    override fun onResume() {
        super.onResume()
        viewModel.loadProducts()
    }
}