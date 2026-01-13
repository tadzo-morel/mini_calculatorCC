package com.example.cc_pratique_inf_355

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CalculatriceSimple() {
    // États pour les entrées, le résultat et l'erreur
    var nombre1 by remember { mutableStateOf("") }
    var nombre2 by remember { mutableStateOf("") }
    var resultat by remember { mutableStateOf("") }
    var messageErreur by remember { mutableStateOf("") }

    // Fonction de calcul centralisée
    fun calculer(operation: String) {
        // Réinitialisation de l'erreur
        messageErreur = ""

        // Vérification si les champs sont vides
        if (nombre1.isBlank() || nombre2.isBlank()) { //
            messageErreur = "Erreur : Veuillez remplir les deux champs."
            resultat = ""
            return
        }

        // Conversion sécurisée en Double
        val n1 = nombre1.toDoubleOrNull()
        val n2 = nombre2.toDoubleOrNull()

        if (n1 == null || n2 == null) {
            messageErreur = "Erreur : Saisie non valide."
            return
        }

        // Calcul selon l'opération choisie
        val calcul = when (operation) {
            "add" -> n1 + n2
            "sub" -> n1 - n2
            "mul" -> n1 * n2
            else -> 0.0
        }

        resultat = "Résultat : $calcul"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
        //verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Ma Calculatrice", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        // Champ 1 (Equivalent EditText)
        OutlinedTextField(
            value = nombre1,
            onValueChange = { nombre1 = it },
            label = { Text("Premier nombre") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)/*  demande au system android d'afficher un clavier numerique uniquement avec des chiffres*/,
            modifier = Modifier.fillMaxWidth()
        )

        // Champ 2 (Equivalent EditText)
        OutlinedTextField(
            value = nombre2,
            onValueChange = { nombre2 = it },
            label = { Text("Deuxième nombre") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Boutons d'opérations
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { calculer("add") }, modifier = Modifier.weight(1f)) {
                Text("Addition")
            }
            Button(onClick = { calculer("sub") }, modifier = Modifier.weight(1f)) {
                Text("Soustraction")
            }
        }

        Button(
            onClick = { calculer("mul") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("Multiplication")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Affichage du résultat (TextView)
        if (resultat.isNotEmpty()) {
            Text(
                text = resultat,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )
        }

        // Affichage de l'erreur (TextView de gestion d'erreurs)
        if (messageErreur.isNotEmpty()) {
            Text(
                text = messageErreur,
                color = Color.Red,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
