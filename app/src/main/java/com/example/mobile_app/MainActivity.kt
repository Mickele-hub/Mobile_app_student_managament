package com.example.mobile_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import android.widget.TextView
import android.widget.Button
import android.content.Intent

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EtudiantAdapter
    private lateinit var tvStats: TextView
    private lateinit var btnGraph: Button
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewEtudiants)
        tvStats = findViewById(R.id.tvStats)
        btnGraph = findViewById(R.id.btnGraph)
        fabAdd = findViewById(R.id.fabAdd)

        adapter = EtudiantAdapter(etudiantsFictifs,
            onEdit = { etudiant -> /* TODO: ouvrir AddEditEtudiantActivity */ },
            onDelete = { etudiant ->
                etudiantsFictifs.remove(etudiant)
                adapter.notifyDataSetChanged()
                updateStats()
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        updateStats()

        btnGraph.setOnClickListener {
            startActivity(Intent(this, GraphActivity::class.java))
        }

        fabAdd.setOnClickListener {
            // TODO: ouvrir AddEditEtudiantActivity
        }
    }

    private fun updateStats() {
        val moyennes = etudiantsFictifs.map { it.moyenne }
        val moyenneClasse = moyennes.average()
        val minMoyenne = moyennes.minOrNull() ?: 0.0
        val maxMoyenne = moyennes.maxOrNull() ?: 0.0
        val admis = moyennes.count { it >= 10 }
        val redoublants = moyennes.count { it < 10 }
        val nbEtudiants = etudiantsFictifs.size
        tvStats.text = "Moyenne classe: %.2f\nMin: %.2f\nMax: %.2f\nAdmis: %d\nRedoublants: %d\nTotal: %d".format(
            moyenneClasse, minMoyenne, maxMoyenne, admis, redoublants, nbEtudiants)
    }
}
