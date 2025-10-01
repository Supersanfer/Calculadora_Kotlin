package com.example.calculadoraalvaro

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadoraalvaro.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
//  vamos a poner el numero que hay en la pantalla y el que guardamos como texto y luego los convertimos a double
    private var numeroPantalla: String = "0"
    private var numeroPrevio: String = ""
    private var operador: String = ""
    private var esperandoSegundoNumero: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        actualizarPantalla()
    }
    // Numeros 0-9
    fun onNumeroClick(view: View) {
        val digito = (view as Button).text.toString()

        if (esperandoSegundoNumero) {
            numeroPantalla = digito
            esperandoSegundoNumero = false
        } else {
            if (numeroPantalla == "0") {
                numeroPantalla = digito
            } else {
                numeroPantalla += digito
            }
        }
        actualizarPantalla()
    }
    fun onOperandoClick(view: View) {
        val operadorPulsado = (view as Button).text.toString()
        if (numeroPrevio.isNotEmpty() && operador.isNotEmpty() && !esperandoSegundoNumero) {
            val num1 = numeroPrevio.toDouble()
            val num2 = numeroPantalla.toDouble()
            var resultado = 0.0
            when (operador) {
                "+" -> resultado = num1 + num2
                "-" -> resultado = num1 - num2
                "X" -> resultado = num1 * num2
                "/" -> {
                    if (num2 != 0.0) {
                        resultado = num1 / num2
                    } else {
                        binding.tvResultado.text = "Error. No es posible"
                        return
                    }
                }
            }
            if (resultado % 1.0 == 0.0) {
                numeroPantalla = resultado.toInt().toString()
            } else {
                numeroPantalla = resultado.toString()
            }
            numeroPrevio = numeroPantalla
            actualizarPantalla()
        } else {

            numeroPrevio = numeroPantalla
        }

        operador = operadorPulsado
        esperandoSegundoNumero = true
    }

    // Cambio de signo
    fun onCambioSignoClick(view: View) {
        if (numeroPantalla.startsWith("-")) {
            numeroPantalla = numeroPantalla.drop(1)

        } else {
            if (numeroPantalla != "0") {
                numeroPantalla = "-$numeroPantalla"
            }
        }
        actualizarPantalla()
    }

    fun onBorrarClick(view: View) {
        if (numeroPantalla.length > 1) {
            numeroPantalla = numeroPantalla.dropLast(1)
        } else {
            numeroPantalla = "0"
        }
        actualizarPantalla()
    }

    // Limpiar pantalla actual (C)
    fun onCEClick(view: View) {
        numeroPantalla = "0"
        actualizarPantalla()
    }

    // Limpiar todo (AC)
    fun onACClick(view: View) {
        numeroPantalla = "0"
        numeroPrevio = ""
        operador = ""
        esperandoSegundoNumero = false
        actualizarPantalla()
    }

    fun onDecimalClick(view: View) {
        if (!numeroPantalla.contains(".")) {
            numeroPantalla += "."
        }
        actualizarPantalla()
    }

    fun onIgualClick(view: View) {
        if (numeroPrevio.isEmpty() || operador.isEmpty()) {
            return
        }

        val num1 = numeroPrevio.toDouble()
        val num2 = numeroPantalla.toDouble()
        var resultado = 0.0

        when (operador) {
            "+" -> resultado = num1 + num2
            "-" -> resultado = num1 - num2
            "X" -> resultado = num1 * num2
            "/" -> {
                if (num2 != 0.0) {
                    resultado = num1 / num2
                } else {
                    binding.tvResultado.text = "Error"
                    return
                }
            }
        }

        if (resultado % 1.0 == 0.0) {
            numeroPantalla = resultado.toInt().toString()
        } else {
            numeroPantalla = resultado.toString()
        }

        // Ahora el resultado se guarda para seguir calculando
        numeroPrevio = numeroPantalla
        operador = ""
        esperandoSegundoNumero = false

        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        binding.tvResultado.text = numeroPantalla
    }
}
