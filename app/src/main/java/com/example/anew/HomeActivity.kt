package com.example.anew

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 🔹 Bottom bar navigation
        val bottomBar = findViewById<LinearLayout>(R.id.bottom_bar)
        val homeTab = bottomBar.getChildAt(0)
        val cartTab = bottomBar.getChildAt(1)
        val accountTab = bottomBar.getChildAt(2)

        homeTab.setOnClickListener {
            // Already in Home
        }

        cartTab.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        accountTab.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Only Product 2 Buy Button → go to CartActivity
        val buy2 = findViewById<Button>(R.id.buy2)
        buy2.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }
}
