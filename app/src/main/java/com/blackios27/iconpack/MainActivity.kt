package com.blackios27.iconpack

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 8, 10)
        window.navigationBarColor = Color.BLACK
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(8, 8, 10))
        }
        root.addView(TextView(this).apply {
            text = "BLACK  iOS 27"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            letterSpacing = 0.08f
        })
        root.addView(TextView(this).apply {
            text = "\nCOLOR ICON PACK\n\nЧёрные стеклянные плитки · цветные символы\n\nВыберите Black iOS 27 в настройках значков совместимого лаунчера."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setLineSpacing(8f, 1f)
        })
        setContentView(root)
    }
}
