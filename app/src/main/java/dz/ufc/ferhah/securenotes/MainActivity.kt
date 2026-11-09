
package dz.ufc.ferhah.securenotes

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private const val TAG = "SecureNotes"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                NoteScreen()
            }
        }
    }
}

@Composable
fun NoteScreen() {

    var note by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "SecureNotes",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = {
                Text("Note (données fictives)")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                // VERSION VOLONTAIREMENT FAIBLE
                // À corriger à l'étape 5
                val noteId = java.util.UUID.randomUUID().toString().take(8)
                Log.d(TAG, "Note enregistrée (id=$noteId)")
            }
        ) {
            Text("Enregistrer")
        }
    }
}
