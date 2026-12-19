
package dz.ufc.ferhah.securenotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import android.content.Intent

// ======================================
// ViewModel
// ======================================

class NotesViewModel : ViewModel() {

    val saisie = mutableStateOf("")
    val notes = mutableStateOf(listOf<String>())
    val message = mutableStateOf("")

    // Relier le champ au ViewModel
    fun modifierSaisie(texte: String) {
        saisie.value = texte
        message.value = ""
    }

    //  À compléter ultérieurement
    fun ajouterNote() {
        val texte = saisie.value.trim()
        if (texte.isEmpty()) {
            message.value = "Écrivez une note."
        } else {
            notes.value = notes.value + texte
            saisie.value = ""
            message.value = ""
        }

    }
}

// ======================================
// MainActivity
// ======================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val model = ViewModelProvider(this)[NotesViewModel::class.java]

        setContent {
            MaterialTheme {

                Column(Modifier.padding(32.dp)) {

                    Text(text = "SecureNotes")

                    // Bouton pour ouvrir DetailActivity
                    Button(onClick = {
                        val demande = Intent(this@MainActivity,DetailActivity::class.java)
                        demande.putExtra("note_id", "1")
                        startActivity(demande)
                    }) {
                        Text("Ouvrir la note de démonstration")
                    }

                    OutlinedTextField(
                        value = model.saisie.value,
                        onValueChange = model::modifierSaisie,
                        label = { Text("Nouvelle note") }
                    )

                    Button(onClick = model::ajouterNote) { Text("Ajouter") }

                    Text(model.message.value)

                    model.notes.value.forEach { note -> Text(note) }

                }
            }
        }
    }
}
