package es.ua.eps.filmoteca

import android.os.Bundle
import android.widget.Button
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class FilmEditActivity : AppCompatActivity() {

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initUI()
    }

    private fun initUI() {
        when (mode) {
            Mode.Layouts -> initLayouts()
            Mode.Compose -> initCompose()
        }
    }

    // -------------------------
    // XML Layouts
    // -------------------------
    private fun initLayouts() {
        setContentView(R.layout.activity_film_edit)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            setResult(RESULT_OK)
            finish()
        }

        findViewById<Button>(R.id.btnCancelar).setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    // -------------------------
    // Compose Theme
    // -------------------------
    @Composable
    fun FilmotecaTheme(
        darkTheme: Boolean = true,
        content: @Composable () -> Unit
    ) {
        val colors = if (darkTheme) DarkColors else LightColors
        MaterialTheme(
            colorScheme = colors,
            content = content
        )
    }

    // -------------------------
    // Compose Screen
    // -------------------------
    private fun initCompose() {
        setContent {
            FilmotecaTheme(darkTheme = true) {
                FilmEditScreen(
                    onGuardar = {
                        setResult(RESULT_OK)
                        finish()
                    },
                    onCancelar = {
                        setResult(RESULT_CANCELED)
                        finish()
                    }
                )
            }
        }
    }

    @Composable
    fun FilmEditScreen(
        onGuardar: () -> Unit,
        onCancelar: () -> Unit
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Editando película",
                    fontSize = 24.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Botón Guardar
                Button(
                    onClick = onGuardar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Guardar", fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Botón Cancelar
                Button(
                    onClick = onCancelar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text("Cancelar", fontSize = 16.sp)
                }
            }
        }
    }
}
