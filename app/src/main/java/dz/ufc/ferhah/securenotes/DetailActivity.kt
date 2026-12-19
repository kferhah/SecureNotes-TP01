package dz.ufc.ferhah.securenotes
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class DetailActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getStringExtra("note_id")

        val texte = if (id == "1") {
            "Acheter du pain"
        } else {
            "Note introuvable."
        }

        setContent {
            MaterialTheme {
                Column(Modifier.padding(32.dp)) {
                    Text(texte)
                }
            }
        }
    }
}