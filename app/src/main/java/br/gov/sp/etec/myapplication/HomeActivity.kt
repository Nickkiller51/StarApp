package br.gov.sp.etec.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ocupados = Intent(this, vagas_ocupadasActivity::class.java)
        val btnOcupados = findViewById<Button>(R.id.button_VagasOcupadas)
        btnOcupados.setOnClickListener {
            startActivity(ocupados)
        }
        val livres = Intent(this, Vagas_livresActivity::class.java)
        val btnLivres = findViewById<Button>(R.id.button_VagasLivres)
        btnLivres.setOnClickListener {
            startActivity(livres)
        }
        val historico = Intent(this, HistoricoActivity::class.java)
        val btnHistorico = findViewById<Button>(R.id.button_Historico)
        btnHistorico.setOnClickListener {
            startActivity(historico)
        }
        val entrada = Intent(this, EntradaAcvtivity::class.java)
        val btnEntrada = findViewById<Button>(R.id.button_Entrada)
        btnEntrada.setOnClickListener {
            startActivity(entrada)
        }
        val saida = Intent(this, SaidaActivity::class.java)
        val btnSaida = findViewById<Button>(R.id.button_Saida)
        btnSaida.setOnClickListener {
            startActivity(saida)
        }
        val logout = Intent(this, MainActivity::class.java)
        val btnLogout = findViewById<Button>(R.id.button_Logout)
        btnLogout.setOnClickListener {
            startActivity(logout)
        }
    }

}