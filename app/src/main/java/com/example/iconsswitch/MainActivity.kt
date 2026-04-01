package com.example.iconsswitch

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import android.widget.ImageView

class MainActivity : AppCompatActivity() {

    private var showingCheck = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Restore state on rotation
        if (savedInstanceState != null) {
            showingCheck = savedInstanceState.getBoolean("SHOWING_CHECK", true)
        }

        val image = findViewById<ImageView>(R.id.iconImage)

        // Apply correct icon immediately (important after rotation)
        updateIcon(image)

        image.setOnClickListener {
            showingCheck = !showingCheck
            updateIcon(image)
        }
    }

    private fun updateIcon(image: ImageView) {
        val drawableRes = if (showingCheck) R.drawable.ic_check else R.drawable.ic_warning
        image.setImageDrawable(AppCompatResources.getDrawable(this, drawableRes))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("SHOWING_CHECK", showingCheck)  // Fixed: was putInt("IMAGE", state)
    }
}