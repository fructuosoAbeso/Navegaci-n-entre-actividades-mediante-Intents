package es.ua.eps.filmoteca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class FilmDataActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_FILM_TITLE = "EXTRA_FILM_TITLE"
    }

    private val REQUEST_EDIT_FILM = 1
    private val mode = Mode.Layouts

    private val DarkColors = darkColorScheme(
        primary = Color(0xFFBB86FC),
        onPrimary = Color.White,
        background = Color(0xFF121212),
        onBackground = Color.White,
        surface = Color(0xFF1E1E1E),
        onSurface = Color.White
    )
    private val LightColors = lightColorScheme()

    private lateinit var tvTituloPelicula: TextView
    private var filmTitleState by mutableStateOf("")
    private lateinit var filmTitle: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        filmTitle = intent.getStringExtra(EXTRA_FILM_TITLE) ?: "Título desconocido"
        filmTitleState = filmTitle // Inicializamos el estado para Compose
        initUI()
    }

    private fun initUI() {
        when (mode) {
            Mode.Layouts -> initLayouts()
            Mode.Compose -> initCompose()
        }
    }

    private fun initLayouts() {
        setContentView(R.layout.activity_film_data)

        tvTituloPelicula = findViewById(R.id.tvTituloPelicula)
        tvTituloPelicula.text = filmTitle

        findViewById<Button>(R.id.btnVerRelacionada).setOnClickListener {
            val intent = Intent(this, FilmDataActivity::class.java)
            intent.putExtra(EXTRA_FILM_TITLE, "$filmTitle - Relacionada")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnEditarPelicula).setOnClickListener {
            val intent = Intent(this, FilmEditActivity::class.java)
            startActivityForResult(intent, REQUEST_EDIT_FILM)
        }

        findViewById<Button>(R.id.btnVolverPrincipal).setOnClickListener {
            val intent = Intent(this, FilmListActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }

    private fun initCompose() {
        setContent {
            FilmotecaTheme(darkTheme = true) {
                FilmDataScreen(
                    filmTitle = filmTitle,
                    onVerRelacionada = {
                        val intent = Intent(this, FilmDataActivity::class.java)
                        intent.putExtra(EXTRA_FILM_TITLE, "$filmTitle - Relacionada")
                        startActivity(intent)
                    },
                    onEditar = {
                        val intent = Intent(this, FilmEditActivity::class.java)
                        startActivityForResult(intent, REQUEST_EDIT_FILM)
                    },
                    onVolverPrincipal = {
                        val intent = Intent(this, FilmListActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                        startActivity(intent)
                    }
                )
            }
        }
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_EDIT_FILM) {
            val editedText = when (resultCode) {
                RESULT_OK -> "$filmTitleState (Editada)"
                RESULT_CANCELED -> "$filmTitleState (No editada)"
                else -> filmTitleState
            }

            if (mode == Mode.Layouts) {
                tvTituloPelicula.text = editedText
            } else if (mode == Mode.Compose) {
                filmTitleState = editedText // ¡Actualizamos el estado para Compose!
            }
        }
    }

    @Composable
    fun FilmotecaTheme(darkTheme: Boolean = true, content: @Composable () -> Unit) {
        val colors = if (darkTheme) DarkColors else LightColors
        MaterialTheme(colorScheme = colors, content = content)
    }

    @Composable
    fun FilmDataScreen(
        filmTitle: String,
        onVerRelacionada: () -> Unit,
        onEditar: () -> Unit,
        onVolverPrincipal: () -> Unit
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = filmTitle, fontSize = 24.sp, color = MaterialTheme.colorScheme.onBackground)
                Spacer(modifier = Modifier.height(32.dp))
                Button(onClick = onVerRelacionada, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text("Ver película relacionada") }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onEditar, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text("Editar película") }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onVolverPrincipal, modifier = Modifier.fillMaxWidth().height(50.dp)) { Text("Volver a la principal") }
            }
        }
    }
}
