package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import com.example.myapplication.ListaAdapter

class ListaActivity : AppCompatActivity() {

    private lateinit var recyclerLista: RecyclerView
    private lateinit var btnAdicionar: Button
    private lateinit var adapter: ListaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        recyclerLista = findViewById(R.id.recyclerLista)
        btnAdicionar = findViewById(R.id.btnAdicionar)

        adapter = ListaAdapter(
            listOf(
                Item("Estudar Android", "Praticar layouts XML e Kotlin"),
                Item("Ler documentação", "Ver mais sobre RecyclerView e Navigation"),
                Item("Enviar projeto", "Finalizar telas e testar")
            )
        )

        recyclerLista.layoutManager = LinearLayoutManager(this)
        recyclerLista.adapter = adapter

        btnAdicionar.setOnClickListener {
            // Aqui você pode abrir uma nova tela de cadastro de item
        }
    }
}

data class Item(val titulo: String, val descricao: String)