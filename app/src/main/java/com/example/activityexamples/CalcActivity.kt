package com.example.activityexamples

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CalcActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calc)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val param1 = intent.getStringExtra("param1");
        val param2 = intent.getStringExtra("param2");

        val textResult = findViewById<TextView>(R.id.text_result)
        try {
            val value1 = param1!!.toInt()
            val value2 = param2!!.toInt()
            textResult.text = "$value1 + $value2 = ${value1 + value2}"
            intent.putExtra("result", value1 + value2)
            setResult(Activity.RESULT_OK, intent)
        } catch (ex: Exception) {
            setResult(Activity.RESULT_CANCELED)
        }

        findViewById<Button>(R.id.button_finish).setOnClickListener {
            finish()
        }
    }
}