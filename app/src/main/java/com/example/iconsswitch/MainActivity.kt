package com.example.iconsswitch

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import android.widget.ImageView

class MainActivity : AppCompatActivity() {

    // Track which icon is currently showing
    private var showingCheck = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val image = findViewById<ImageView>(R.id.iconImage)

        // Click anywhere on the image to toggle icons
        image.setOnClickListener {
            if (showingCheck) {
                // Switch to PNG warning icon
                image.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.ic_warning)
                )
                showingCheck = false
            } else {
                // Switch back to SVG check icon
                image.setImageDrawable(
                    AppCompatResources.getDrawable(this, R.drawable.ic_check)
                )
                showingCheck = true
            }
        }
    }
}