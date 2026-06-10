package com.example.campsitecommanderapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity


class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        val itemName = intent.getStringArrayExtra("Item Name") ?: arrayOf()
        val category = intent.getStringArrayExtra("Category") ?: arrayOf()
        val quantity = intent.getFloatArrayExtra("Quantity") ?: floatArrayOf()
        val comments = intent.getStringArrayExtra("Comments") ?: arrayOf()

        val listView = findViewById<ListView>(R.id.listView)

        val details = itemName.indices.map { i ->
            "${itemName[i]}: Category ${category[i]}, Quantity ${quantity[i]}, Comments: ${comments[i]}"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, details)
        listView.adapter = adapter

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener { finish() }
    }
    }