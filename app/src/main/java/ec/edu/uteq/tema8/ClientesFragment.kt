package ec.edu.uteq.tema8

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

/**
 * Diapositiva 18: fragment que navega hacia DetalleFragment mediante la acción
 * action_clientes_to_detalle definida en nav_graph.xml.
 */
class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_detalle).setOnClickListener {
            findNavController().navigate(R.id.action_clientes_to_detalle)
        }
    }
}
