package com.example.christophercrayton_tickethub

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
//Christopher Crayton
//November 29, 2026
//PA Concert Ticket Mobile App
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //add the icon to the Action Bar
        val actionBar = supportActionBar
        actionBar!!.setIcon(R.mipmap.ic_launcher_foreground)
        actionBar.setDisplayUseLogoEnabled(true)
        actionBar.setDisplayShowHomeEnabled(true)

        //get the UI controls with the values
        val festival = findViewById<Spinner>(R.id.festSpinner)
        val tickets = findViewById<EditText>(R.id.txtAmount)
        val totalCost = findViewById<TextView>(R.id.txtPrice)

        //get the button
        val btnPayment = findViewById<Button>(R.id.btnPayment)

        btnPayment.setOnClickListener {
            val festSel = festival.selectedItem.toString()
            val numTickets = tickets.text.toString().toInt()

            //convert the festival choice to its ticket price
            val choiceArr = resources.getStringArray(R.array.strarr_festival)
            var price = 0.0
            if (festSel == choiceArr[0]) {
                price = 49.99
            } else if (festSel == choiceArr[1]) {
                price = 45.99
            } else if (festSel == choiceArr[2]) {
                price = 42.99
            }

            //calculate the total cost & set the text
            val total = numTickets * price
            val txtTotal = String.format("%.2f", total)
            totalCost.text = "Total Cost for $festSel: $$txtTotal"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}