package com.mercyrooted.app

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val welcome = TextView(this).apply {
            text = getString(R.string.welcome_message)
            textSize = 24f
            setPadding(48, 48, 48, 48)
        }

        setContentView(welcome)
    }
}
