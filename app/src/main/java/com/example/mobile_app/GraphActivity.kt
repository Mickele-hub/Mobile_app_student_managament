package com.example.mobile_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

class GraphActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pieChart = PieChart(this)
        setContentView(pieChart)

        val moyennes = etudiantsFictifs.map { it.moyenne }
        val moyenneClasse = moyennes.average().toFloat()
        val minMoyenne = (moyennes.minOrNull() ?: 0.0).toFloat()
        val maxMoyenne = (moyennes.maxOrNull() ?: 0.0).toFloat()

        val entries = listOf(
            PieEntry(moyenneClasse, "Classe"),
            PieEntry(minMoyenne, "Min"),
            PieEntry(maxMoyenne, "Max")
        )
        val dataSet = PieDataSet(entries, "Moyennes")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        val data = PieData(dataSet)
        pieChart.data = data
        pieChart.description.text = "Visualisation des moyennes"
        pieChart.animateY(1500)
    }
}
