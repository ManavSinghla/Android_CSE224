package com.example.mythirddemoclass

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity8 : AppCompatActivity() {
    lateinit var nametext: TextView
    lateinit var nameEdit: EditText
    lateinit var clickBT: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main8)
        nametext=findViewById(R.id.tv4)
        nameEdit=findViewById(R.id.et5)
        clickBT=findViewById(R.id.bn3)
        clickBT.setOnClickListener {
            var name=nameEdit.text.toString()
            nametext.text="Welcome "+name
        }
    }
}