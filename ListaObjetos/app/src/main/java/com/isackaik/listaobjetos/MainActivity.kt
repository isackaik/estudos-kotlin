package com.isackaik.listaobjetos

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.isackaik.listaobjetos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ArrayAdapter<Utilizador>
    private var listaUtilizadores = ArrayList<Utilizador>()
    private var utilizadorAtual = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listaUtilizadores.add(Utilizador("Isack", "1234"))
        listaUtilizadores.add(Utilizador("Maria", "abcd"))
        listaUtilizadores.add(Utilizador("João", "5678"))
        listaUtilizadores.add(Utilizador("Ana", "efgh"))

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaUtilizadores)
        binding.listViewUtilizadores.adapter = adapter

        binding.listViewUtilizadores.setOnItemClickListener { _, _, position, _ ->
            binding.editUsername.setText(listaUtilizadores[position].username)
            binding.editPassword.setText(listaUtilizadores[position].password)
            utilizadorAtual = position
        }

        binding.buttonInserir.setOnClickListener {
            val username = binding.editUsername.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()
            inserirUtilizador(username, password)
        }
        binding.buttonEditar.setOnClickListener {
            editarUtilizador()
        }
        binding.buttonDeletar.setOnClickListener {
            removerUtilizador()
        }

    }

    private fun editarUtilizador() {
        val username = binding.editUsername.text.toString().trim()
        val password = binding.editPassword.text.toString().trim()
        if (utilizadorAtual < 0 && (username.isEmpty() || password.isEmpty())) {
            return
        }
        listaUtilizadores[utilizadorAtual].username = username
        listaUtilizadores[utilizadorAtual].password = password
        adapter.notifyDataSetChanged()
        limparCampos()
    }

    private fun removerUtilizador() {
        if (utilizadorAtual < 0) {
            return
        }
        listaUtilizadores.removeAt(utilizadorAtual)
        adapter.notifyDataSetChanged()
        limparCampos()
    }

    private fun inserirUtilizador(username: String, password: String) {
        if (username.isNotEmpty() && password.isNotEmpty()) {
            listaUtilizadores.add(Utilizador(username, password))
            adapter.notifyDataSetChanged()
            limparCampos()
        } else {
            Toast.makeText(
                this, "Por favor, preencha todos os campos.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun limparCampos() {
        binding.editUsername.text.clear()
        binding.editPassword.text.clear()
        utilizadorAtual = -1
    }
}