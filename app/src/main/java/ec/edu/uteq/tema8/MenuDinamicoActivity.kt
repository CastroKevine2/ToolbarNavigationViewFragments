package ec.edu.uteq.tema8

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

/**
 * Sílabo "Generación del Menú Dinámico NavigationView":
 * una sola Activity donde los items del menú se crean en tiempo de ejecución
 * con menu.add() y el clic actualiza el contenido de un fragment (Fragment1).
 */
class MenuDinamicoActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var fragment: Fragment1
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var menu: Menu

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_dinamico)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_dinamico)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout_dinamico)
        val navView = findViewById<NavigationView>(R.id.nav_view_dinamico)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.nav_abrir, R.string.nav_cerrar
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Página 2: agregar un Fragment de contenidos
        fragment = Fragment1()
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.content_frame2, fragment)
            .addToBackStack(null)
            .commit()

        // Páginas 4 y 5: escuchar los clics y crear el menú dinámico
        navView.setNavigationItemSelectedListener(this)
        menu = navView.menu
        crearMenuDinamico()

        // Mismo criterio del Tema 8: Atrás cierra el panel primero
        val closeDrawer = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                drawerLayout.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, closeDrawer)
        drawerLayout.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerSlide(view: View, offset: Float) {
                closeDrawer.isEnabled = offset > 0f
            }

            override fun onDrawerClosed(view: View) {
                closeDrawer.isEnabled = false
            }
        })
        closeDrawer.isEnabled = drawerLayout.isDrawerVisible(GravityCompat.START)

        // Insets: las barras del sistema no tapan el contenido
        val content = findViewById<View>(R.id.demo_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // La cabecera del panel dinámico también empieza debajo de la barra de estado
        ViewCompat.setOnApplyWindowInsetsListener(navView) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }

    /**
     * Página 4: crea 10 opciones en tiempo de ejecución.
     * Parámetros de menu.add(): groupId, itemId, order, title.
     */
    private fun crearMenuDinamico() {
        for (i in 1..10) {
            val newItem: MenuItem = menu.add(Menu.NONE, i, i, "Item ID: " + i)
            newItem.setIcon(R.drawable.iconmenu)
        }
    }

    /** Página 5: capturar el evento clic sobre los items. */
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        fragment.setContent(getString(R.string.contenido_item, item.itemId))
        item.isChecked = true
        supportActionBar?.title = item.title
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}
