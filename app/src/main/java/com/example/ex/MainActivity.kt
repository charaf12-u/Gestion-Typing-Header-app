package com.example.ex

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ex.databinding.ActivityMainBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
class MainActivity : AppCompatActivity() {


    //toolbar
   private lateinit var binding: ActivityMainBinding


    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initUI()











        // 3inda dart 3ala button fab
        // id de fab
        val fab =findViewById<FloatingActionButton>(R.id.fab)
        fab.setOnClickListener{
            // inti9al ila FormActivity
            val inten = Intent(this,FormActivity::class.java)
            startActivity(inten)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_nav_bar, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.home -> {
                Toast.makeText(this,"home",Toast.LENGTH_SHORT).show()
                return true
            }
            R.id.setting -> {
                Toast.makeText(this,"setting",Toast.LENGTH_SHORT).show()
                return true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }


    // 3inda dart 3ala 3anasir toolbar
    private fun initUI(){
        // button de menu
        binding.custom.menu.setOnClickListener(){
            Toast.makeText(this,"Menu",Toast.LENGTH_SHORT).show()
        }
        // button de quiter
        binding.custom.ivBack.setOnClickListener(){
            finishAffinity()
        }
        // button de netufication
        binding.custom.ivnoti.setOnClickListener(){
            Toast.makeText(this,"Notification",Toast.LENGTH_SHORT).show()
        }
    }

}
