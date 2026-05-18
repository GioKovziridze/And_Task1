package com.example.kovziridze_task1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
class PaymentActivity : AppCompatActivity() {

    private var basePrice = 0.0
    private val discountRate = 0.05
    private val expressShippingCost = 1700.0
    private var isExpress = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val carName = intent.getStringExtra("car_name") ?: ""
        basePrice = intent.getDoubleExtra("car_price", 0.0)
        val carImage = intent.getIntExtra("car_image", 0)

        if (carImage != 0) {
            findViewById<ImageView>(R.id.itemImage).setImageResource(carImage)
        }

        val discountedPrice = basePrice * (1 - discountRate)

        findViewById<TextView>(R.id.itemName).text = carName
        findViewById<TextView>(R.id.itemPrice).text = "$${"%,.0f".format(discountedPrice)}"

        updateTotal()

        val radioStandard = findViewById<RadioButton>(R.id.radioStandard)
        val radioExpress = findViewById<RadioButton>(R.id.radioExpress)

        radioStandard.setOnClickListener {
            isExpress = false
            updateTotal()
        }

        radioExpress.setOnClickListener {
            isExpress = true
            updateTotal()
        }

        val btnPay = findViewById<Button>(R.id.btnPay)
        btnPay.setOnClickListener {
            val intent = Intent(this, DoneActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateTotal() {
        val discountedPrice = basePrice * (1 - discountRate)
        val total = if (isExpress) discountedPrice + expressShippingCost else discountedPrice
        findViewById<TextView>(R.id.totalAmount).text = "$${"%,.0f".format(total)}"
    }
}
