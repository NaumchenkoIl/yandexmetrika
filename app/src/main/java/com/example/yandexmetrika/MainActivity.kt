package com.example.yandexmetrika

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import io.appmetrica.analytics.AppMetrica

class MainActivity : AppCompatActivity() {

    private var clicks = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnEvent).setOnClickListener {
            clicks++
            AppMetrica.reportEvent("demo_button_clicked")
            Toast.makeText(this, "Событие отправлено: $clicks", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnPurchase).setOnClickListener {
            AppMetrica.reportEvent("demo_purchase_clicked")
            Toast.makeText(this, "Покупка отправлена", Toast.LENGTH_SHORT).show()
        }
    }
}