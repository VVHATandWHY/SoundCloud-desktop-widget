
package com.soundcloud.widget

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "SoundCloud Dynamic Widget"
            textSize = 22f
        }

        layout.addView(title)
        setContentView(layout)
    }
}
