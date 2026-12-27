

package com.example.ex

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity


@Suppress("DEPRECATION")
class HomeActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        //splash screen  (safha li katban fbidayat lablication)
        Handler().postDelayed({
            val iten = Intent(this@HomeActivity,MainActivity::class.java)
            finish()
            startActivity(iten)

        },3000)





    }
}