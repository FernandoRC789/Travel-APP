package com.nickrodriguez.travelapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash_screen)

        //esperar 3 segundos
        Handler(Looper.getMainLooper()).postDelayed({
            //ir al login
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            //cerrar splash
            finish()
        },4000)
    }
}