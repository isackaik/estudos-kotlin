package com.isackaik.menurestaurante

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.isackaik.menurestaurante.databinding.ActivityDadosPedidoBinding
import java.util.Locale

class DadosPedidoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDadosPedidoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDadosPedidoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val i = intent
        val quantCafe = i.getStringExtra("quant_cafe").toString().toInt()
        val quantChocolate = i.getStringExtra("quant_chocolate").toString().toInt()
        val quantPao = i.getStringExtra("quant_pao").toString().toInt()
        val precoCafe = i.getDoubleExtra("preco_cafe", 0.0)
        val precoChocolate = i.getDoubleExtra("preco_chocolate", 0.0)
        val precoPao = i.getDoubleExtra("preco_pao", 0.0)

        val textoResumo = "Resumo do pedido:\n" +
                "Café: $quantCafe x R$${String.format(Locale.US, "%.2f", precoCafe)} = R$${String.format(Locale.US, "%.2f", quantCafe * precoCafe)}\n" +
                "Chocolate: $quantChocolate x R$${String.format(Locale.US, "%.2f", precoChocolate)} = R$${String.format(Locale.US, "%.2f", quantChocolate * precoChocolate)}\n" +
                "Pão: $quantPao x R$${String.format(Locale.US, "%.2f", precoPao)} = R$${String.format(Locale.US, "%.2f", quantPao * precoPao)}\n"

        binding.textResumo. text = textoResumo
    }
}