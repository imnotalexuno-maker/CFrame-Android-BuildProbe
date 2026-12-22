package com.cframe.buildprobe

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    private external fun rustMessage(): String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        System.loadLibrary("buildprobe")
        setContentView(TextView(this).apply {
            text = rustMessage()
            textSize = 20f
            setPadding(32, 32, 32, 32)
        })
    }
}
