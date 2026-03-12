package com.example.aula1

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MainActivity : AppCompatActivity() {

    private val TAG="INFOTESTE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.i(TAG,"onCreate")



    }
    /*1 Activity é criada*/
    override fun onStart(){
        super.onStart()
        Log.i(TAG,"onStart")

    }

    /*2*Activity esta visivel ao usuario*/
    override fun onResume(){
        super.onResume()
        Log.i(TAG,"onResume")
    }

    /*3 Activity pronta para o uso*/
    override fun onPause(){
        super.onPause()
        Log.i(TAG,"onPause")
    }

    /*4 Activity esta NAO visivel ao usuario*/
    override fun onStop(){
        super.onStop()
        Log.i(TAG,"onStop")
    }

    /* 5 Activity invisivel ao usuario*/
    override fun onDestroy(){
        super.onDestroy()
        Log.i(TAG,"onDestroy")
    }
}