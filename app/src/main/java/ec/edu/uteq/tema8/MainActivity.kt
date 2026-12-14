package ec.edu.uteq.tema8

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

/**
 * Contenedor único del Tema 8: Toolbar, NavigationView y Fragments.
 * El menú lateral y la barra permanecen; solo cambia el contenido del NavHost.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Diapositiva 15: conexión con el NavController
        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = host.navController

        // Diapositiva 16: NavigationUI con los siete destinos principales.
        // AppBarConfiguration define qué destinos muestran el icono del menú (☰)
        // y cuál es secundario (flecha Up).
        val config = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.clientesFragment,
                R.id.productosFragment,
                R.id.noticiasFragment,
                R.id.revistasFragment,
                R.id.videosFragment,
                R.id.tiktokFragment
            ),
            drawer
        )
        NavigationUI.setupWithNavController(toolbar, navController, config)
        NavigationUI.setupWithNavController(navView, navController)

        // Diapositiva 22: acciones adicionales en el menú de la toolbar (opcional)
        toolbar.inflateMenu(R.menu.toolbar_menu)
        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_info -> {
                    Toast.makeText(this, "Mi App", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_dinamico -> {
                    // Demo del sílabo: menú dinámico NavigationView
                    startActivity(Intent(this, MenuDinamicoActivity::class.java))
                    true
                }
                else -> false
            }
        }

        // Diapositiva 20: Atrás cierra el menú lateral primero
        val closeDrawer = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, closeDrawer)
        drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerSlide(view: View, offset: Float) {
                closeDrawer.isEnabled = offset > 0f
            }

            override fun onDrawerClosed(view: View) {
                closeDrawer.isEnabled = false
            }
        })
        closeDrawer.isEnabled = drawer.isDrawerVisible(GravityCompat.START)

        // Diapositiva 24: las barras del sistema no tapan el contenido (edge-to-edge)
        val content = findViewById<View>(R.id.main_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // El panel lateral también debe empezar debajo de la barra de estado:
        // sin este ajuste la cabecera UTEQ quedaría oculta tras el reloj.
        ViewCompat.setOnApplyWindowInsetsListener(navView) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }
}
