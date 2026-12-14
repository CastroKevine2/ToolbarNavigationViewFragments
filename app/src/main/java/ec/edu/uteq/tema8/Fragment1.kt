package ec.edu.uteq.tema8

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

/**
 * Sílabo "Generación del Menú Dinámico NavigationView" (página 3):
 * Fragment que expone su TextView desde fuera mediante setContent().
 */
class Fragment1 : Fragment() {

    lateinit var vista: View
    lateinit var txt: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        vista = inflater.inflate(R.layout.fragment_1, container, false)
        txt = vista.findViewById(R.id.txtMensajeFragment)
        return vista
    }

    /** Establece el cambio a la UI desde dentro del fragment. */
    fun setContent(texto: String) {
        txt.text = texto
    }
}
