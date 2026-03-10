package com.example.mobile_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EtudiantAdapter(
    private val etudiants: MutableList<Etudiant>,
    private val onEdit: (Etudiant) -> Unit,
    private val onDelete: (Etudiant) -> Unit
) : RecyclerView.Adapter<EtudiantAdapter.EtudiantViewHolder>() {

    class EtudiantViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNom: TextView = view.findViewById(R.id.tvNom)
        val tvNumEt: TextView = view.findViewById(R.id.tvNumEt)
        val tvNotes: TextView = view.findViewById(R.id.tvNotes)
        val tvMoyenne: TextView = view.findViewById(R.id.tvMoyenne)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EtudiantViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_etudiant, parent, false)
        return EtudiantViewHolder(view)
    }

    override fun onBindViewHolder(holder: EtudiantViewHolder, position: Int) {
        val etudiant = etudiants[position]
        holder.tvNom.text = etudiant.nom
        holder.tvNumEt.text = "Numéro: ${etudiant.numEt}"
        holder.tvNotes.text = "Math: ${etudiant.noteMath} | Phys: ${etudiant.notePhys}"
        holder.tvMoyenne.text = "Moyenne: %.2f".format(etudiant.moyenne)
        holder.btnEdit.setOnClickListener { onEdit(etudiant) }
        holder.btnDelete.setOnClickListener { onDelete(etudiant) }
    }

    override fun getItemCount(): Int = etudiants.size
}
