package com.example.kovziridze_task1

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView

class MainActivity : AppCompatActivity() {

    data class Car(val name: String, val price: Double, val imageRes: Int)

    private val cars = listOf(
        Car("BMW M3 (F80 generation)", 38000.0, R.drawable.bmw),
        Car("Mercedes-Benz CLA-Class (Second Generation)", 46400.0, R.drawable.mercedes),
        Car("Porsche 911 GT3 RS (991.1 Generation)", 189000.0, R.drawable.porsche),
        Car("Ferrari 488 Spider", 260000.0, R.drawable.ferrari)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val container = findViewById<LinearLayout>(R.id.carsContainer)

        for (car in cars) {
            val card = layoutInflater.inflate(R.layout.item_car, container, false)

            card.findViewById<ImageView>(R.id.carImage).setImageResource(car.imageRes)
            card.findViewById<TextView>(R.id.carName).text = car.name
            card.findViewById<TextView>(R.id.carPrice).text = "$${"%,.0f".format(car.price)}"

            card.setOnClickListener {
                val intent = Intent(this, PaymentActivity::class.java)
                intent.putExtra("car_name", car.name)
                intent.putExtra("car_price", car.price)
                intent.putExtra("car_image", car.imageRes)
                startActivity(intent)
            }

            container.addView(card)
        }
    }
}
