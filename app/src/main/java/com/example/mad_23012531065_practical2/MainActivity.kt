package com.example.mad_23012531065_practical2

import android.nfc.Tag
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import kotlin.math.log

class MainActivity : AppCompatActivity() {
    val TAG = "MainActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Toast.makeText(this, "Hello World", Toast.LENGTH_SHORT).show()
//        Snackbar.make(findViewById(R.id.main), "Hello World", Snackbar.LENGTH_SHORT).show()
    }
    override fun onStart(){
        super.onStart()
        Log.i(TAG, "onStart Fun")
        Toast.makeText(this, "onStart Fun", Toast.LENGTH_SHORT).show()
        Snackbar.make(findViewById(R.id.main), "onStart Fun", Snackbar.LENGTH_SHORT).show()
    }
    override fun onResume(){
        super.onResume()
        Log.i(TAG, "onResume Fun")
        Toast.makeText(this, "onResume Fun", Toast.LENGTH_SHORT).show()
        Snackbar.make(findViewById(R.id.main), "onResume Fun", Snackbar.LENGTH_SHORT).show()
    }
}