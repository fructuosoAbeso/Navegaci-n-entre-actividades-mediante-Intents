package es.ua.eps.filmoteca

import android.content.Intent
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

class FilmListActivity : AppCompatActivity() {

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
    // XML Layout
    // -------------------------
    private fun initLayouts() {
        setContentView(R.layout.activity_film_list)

        findViewById<Button>(R.id.btPeliculaA).setOnClickListener {
            val intent = Intent(this, FilmDataActivity::class.java)
            intent.putExtra(FilmDataActivity.EXTRA_FILM_TITLE, "Película A")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnpeliculaB).setOnClickListener {
            val intent = Intent(this, FilmDataActivity::class.java)
            intent.putExtra(FilmDataActivity.EXTRA_FILM_TITLE, "Película B")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnAcercaDe).setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }
    }

    // -------------------------
    // Compose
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

    private fun initCompose() {
        setContent {
            FilmotecaTheme(darkTheme = true) {
                FilmListScreen(
                    onFilmAClick = {
                        val intent = Intent(this, FilmDataActivity::class.java)
                        intent.putExtra(FilmDataActivity.EXTRA_FILM_TITLE, "Película A")
                        startActivity(intent)
                    },
                    onFilmBClick = {
                        val intent = Intent(this, FilmDataActivity::class.java)
                        intent.putExtra(FilmDataActivity.EXTRA_FILM_TITLE, "Película B")
                        startActivity(intent)
                    },
                    onAboutClick = {
                        val intent = Intent(this, AboutActivity::class.java)
                        startActivity(intent)
                    }
                )
            }
        }
    }

    @Composable
    fun FilmListScreen(
        onFilmAClick: () -> Unit,
        onFilmBClick: () -> Unit,
        onAboutClick: () -> Unit
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = onFilmAClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Ver Película A", fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onFilmBClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Ver Película B", fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onAboutClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Acerca de", fontSize = 16.sp)
                }
            }
        }
    }
}
