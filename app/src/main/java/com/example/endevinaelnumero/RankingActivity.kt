
package com.example.endevinaelnumero

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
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

        // Ordenamos los jugadores de mayor a menor puntuación
        val jugadoresOrdenados = MainActivity.ranking.sortedByDescending {
            it.puntuacion
        }

        // Añadimos cada jugador a una nueva fila
        jugadoresOrdenados.forEachIndexed { index, player ->

            val fila = TableRow(this)

            fila.addView(crearCelda((index + 1).toString()))
            fila.addView(crearCelda(player.username))
            fila.addView(crearCelda(player.puntuacion.toString()))

            tabla.addView(fila)
        }

        b.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    // Método para crear las celdas de la tabla
    private fun crearCelda(texto: String): TextView {

        val celda = TextView(this)

        celda.text = texto
        celda.textSize = 16f
        celda.gravity = Gravity.CENTER
        celda.setPadding(16, 12, 16, 12)

        celda.layoutParams = TableRow.LayoutParams(
            0,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            1f
        )

        return celda
    }
}
