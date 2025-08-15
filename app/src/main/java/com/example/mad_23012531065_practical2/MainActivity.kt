package com.example.mad_23012531065_practical2

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
    }
    override fun onResume(){
        super.onResume()
        Log.i(TAG, "onResume Fun")
        Toast.makeText(this, "onResume Fun", Toast.LENGTH_SHORT).show()
    }
    override fun onPause(){
        super.onPause()
        Log.i(TAG, "onPause Fun")
        Toast.makeText(this, "onPause Fun", Toast.LENGTH_SHORT).show()
    }
    override fun  onStop(){
        super.onStop()
        Log.i(TAG, "onStop Fun")
        Toast.makeText(this, "onStop Fun", Toast.LENGTH_SHORT).show()
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.i(TAG, "onDestroy Fun")
        Toast.makeText(this, "onDestroy Fun", Toast.LENGTH_SHORT).show()
    }
    override fun onRestart(){
        super.onRestart()
        Log.i(TAG, "onRestart Fun")
        Toast.makeText(this, "onRestart Fun", Toast.LENGTH_SHORT).show()
    }

}