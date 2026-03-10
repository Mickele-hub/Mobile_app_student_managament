package com.example.mobile_app

// Modèle de données fictif

data class Etudiant(
    val numEt: Int,
    var nom: String,
    var noteMath: Double,
    var notePhys: Double
) {
    val moyenne: Double
        get() = (noteMath + notePhys) / 2
}

// Liste fictive
val etudiantsFictifs = mutableListOf(
    Etudiant(1, "Alice", 15.0, 14.0),
    Etudiant(2, "Bob", 8.0, 12.0),
    Etudiant(3, "Carla", 17.0, 16.0),
    Etudiant(4, "David", 9.0, 7.0),
    Etudiant(5, "Eva", 13.0, 11.0)
)
