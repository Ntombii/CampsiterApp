package com.example.campsitecommanderapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity



class MainActivity : AppCompatActivity() {
    private var itemName = arrayOf("Tent","Oil","Beef Biltong","Coal","FlashLight")
    private var category = arrayOf("Shelter", "Flameable","Food","Flammable","Safety")
    private var quantity = floatArrayOf(2f,12f,13f,6f,4f)
    private var comments = arrayOf("Waterproof","Check Leakage","Check expire date","Black","Check batteries")

    private lateinit var layoutContainer: LinearLayout
    private lateinit var txtCampsiteItems: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        layoutContainer = findViewById(R.id.layoutContainer)
        txtCampsiteItems = findViewById(R.id.txtCampsiteItems)
        val btnDetails = findViewById<Button>(R.id.btnDetails)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnExit = findViewById<Button>(R.id.btnExit)


        displayItemPacked()
////            btnCalcAverage.setOnClickListener {
        calculateTotalItemPacked()
////                txtAverage.text="Weather Average : ${calculateAverage()}"--!>
//            }
        btnDetails.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("Item Name", itemName)
            intent.putExtra("Category", category)
            intent.putExtra("Quantity", quantity)
            intent.putExtra("Comments", comments)
            startActivity(intent)
        }

        btnClear.setOnClickListener {

            itemName = Array(comments.size) { "Unknown" }
            category = Array(category.size) { "Unknown" }
            quantity = FloatArray(quantity.size) { 0f }
            comments = Array(comments.size) { "Unknown" }
            displayItemPacked()
            txtCampsiteItems.text = ""
            Toast.makeText(this, "No data.Kindly re-input data.", Toast.LENGTH_SHORT).show()
        }

        btnExit.setOnClickListener { finish() }
    }

    private fun displayItemPacked() {
        layoutContainer.removeAllViews()
        for (i in itemName.indices) {
            val itemLayout = layoutInflater.inflate(R.layout.item_gear, layoutContainer, false)

            val edtItemName = itemLayout.findViewById<EditText>(R.id.edtItemName)
            val edtCategory = itemLayout.findViewById<EditText>(R.id.edtCategory)
            val edtQuantity = itemLayout.findViewById<EditText>(R.id.edtQuantity)
            val edtComments = itemLayout.findViewById<EditText>(R.id.edtComments)
            val btnSave = itemLayout.findViewById<Button>(R.id.btnSave)

            edtItemName.setText(itemName[i])
            edtCategory.setText(category[i])
            edtQuantity.setText(quantity[i].toString())
            edtComments.setText(comments[i])

            btnSave.setOnClickListener {
                itemName[i] = edtItemName.text.toString()
                quantity[i] = edtQuantity.text.toString().toFloatOrNull() ?: quantity[i]
                comments[i] = edtComments.text.toString()
                calculateTotalItemPacked()
                Toast.makeText(this, "${itemName[i]} updated!", Toast.LENGTH_SHORT).show()
            }

            layoutContainer.addView(itemLayout)
        }
    }

    private fun calculateTotalItemPacked() {
        var sum = 0f
        for (q in quantity) {
            sum += q
        }
        txtCampsiteItems.text = "Total Items Packed: $sum"
    }
}

