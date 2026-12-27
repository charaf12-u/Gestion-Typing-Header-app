package com.example.ex
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class FormActivity : AppCompatActivity() {
    @SuppressLint("UseSwitchCompatOrMaterialCode", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form2)



        // les id
        val name = findViewById<EditText>(R.id.nome)
        val CIN = findViewById<EditText>(R.id.CIN)
        val btn = findViewById<Button>(R.id.btn)
        val RBM = findViewById<RadioButton>(R.id.M)
        val RBF = findViewById<RadioButton>(R.id.F)


        // button fab return
        val fab =findViewById<FloatingActionButton>(R.id.fab_reteur)
        fab.setOnClickListener{
            val inten1 = Intent(this, MainActivity::class.java)
            startActivity(inten1)
        }

        // button ajouter employer
        btn.setOnClickListener {
            if (name.text.isNotEmpty() && (RBM.isChecked || RBF.isChecked) && CIN.text.isNotEmpty()) {
                //texte of les inputs
                val n =name.text.toString()
                val e=CIN.text.toString()
                //variable de sex
                val sexe: String
                if (RBM.isChecked){
                    sexe = "MASCULIN"
                }else{
                    sexe = "FIMININ"
                }

                // message par toast to afiche ma3lomat de employer
                val message = "C'est ajouter \n   Nome : $n \n   Email : $e \n   Sexe : $sexe"
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                // suprimer le text par inputs
                name.setText("")
                CIN.setText("")
                RBM.isChecked = false
                RBF.isChecked = false
            } else {
                // message par toast les inputs == null
                Toast.makeText(this, "Veuillez saisir toutes les données !!!", Toast.LENGTH_SHORT).show()
            }
        }

    }
}