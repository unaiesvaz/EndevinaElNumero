
package com.example.endevinaelnumero

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class RankingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ranking)

        val b = findViewById<Button>(R.id.buttonNewGame)
        val tabla = findViewById<TableLayout>(R.id.tableLayoutRanking)

        // Ordenamos los jugadores de mayor a menor puntuacion
        val jugadoresOrdenados = MainActivity.ranking.sortedByDescending {
            it.puntuacion
        }

        // Recorremos la lista
        var posicion = 1

        for (player in jugadoresOrdenados) {

            // Creamos una fila
            val fila = TableRow(this)

            // Creamos el TextView de la posicion
            val numero = TextView(this)
            numero.text = posicion.toString()
            numero.gravity = Gravity.CENTER

            // Creamos el TextView del nombre
            val nombre = TextView(this)
            nombre.text = player.username
            nombre.gravity = Gravity.CENTER

            // Creamos el TextView de la puntuacion
            val puntos = TextView(this)
            puntos.text = player.puntuacion.toString()
            puntos.gravity = Gravity.CENTER

            // Añadimos los TextView a la fila
            fila.addView(numero)
            fila.addView(nombre)
            fila.addView(puntos)

            // Añadimos la fila a la tabla
            tabla.addView(fila)

            posicion++
        }

        // Boton para empezar una nueva partida
        b.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
