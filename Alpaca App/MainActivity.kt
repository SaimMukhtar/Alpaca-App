//MainActivity.kt

package com.example.alpakaElection

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}

class MainActivity : AppCompatActivity() {

    private val viewModel: AlpacaViewModel by lazy {
        ViewModelProvider(this).get(AlpacaViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val adapter = AlpacaAdapter {
            viewModel.fetchData(it)
        }

        val layoutManager = LinearLayoutManager(this)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView).apply {
            this.adapter = adapter
            this.layoutManager = layoutManager
        }

        viewModel.alpacaLotList.observe(this, Observer {
            adapter.submitList(it)
        })
    }
}
