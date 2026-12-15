package com.myiptv.app

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)
        textView.text = "My IPTV চালু হয়েছে"
        textView.textSize = 36f
        textView.setTextColor(Color.WHITE)
        textView.gravity = Gravity.CENTER

        setContentView(textView)
    }
}
