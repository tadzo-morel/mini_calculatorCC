package com.example.cc_pratique_inf_355
/**
 * Fonction qui retourne une nouvelle liste contenant uniquement les nombres pairs.
 */
fun filtrerPairs(liste: List<Int>): List<Int> {
    return liste.filter { it % 2 == 0 }
}

/**
 * Fonction de test en console
 */
fun main() {
    val maListe = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 15, 22)

    val resultat = filtrerPairs(maListe)

    println("--- Test Exercice 1 ---")
    println("Liste d'origine : $maListe")
    println("Nombres pairs uniquement : $resultat")
}
