
package com.xpn.personalterminal

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 11, 20)
    private val cyan = Color.rgb(0, 229, 255)
    private lateinit var output: TextView
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 18)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "XpN PERSONAL TERMINAL"
            textSize = 21f
            setTextColor(cyan)
            typeface = Typeface.MONOSPACE
            gravity = Gravity.CENTER
            setPadding(0, 15, 0, 20)
        }

        output = TextView(this).apply {
            text = """
                Welcome to XpN Terminal
                Android Personal Terminal
                Type help to see commands.

                $ 
                
            """.trimIndent()
            textSize = 14f
            setTextColor(Color.GREEN)
            typeface = Typeface.MONOSPACE
            setPadding(12, 12, 12, 12)
        }

        val scroll = ScrollView(this).apply {
            addView(output)
        }

        input = EditText(this).apply {
            hint = "Enter command..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            setSingleLine(true)
            textSize = 15f
        }

        val run = Button(this).apply {
            text = "RUN COMMAND"
            setTextColor(Color.BLACK)
            setBackgroundColor(cyan)
            setOnClickListener {
                executeCommand(input.text.toString().trim())
                input.text.clear()
            }
        }

        root.addView(title)
        root.addView(scroll, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))
        root.addView(input)
        root.addView(run)

        setContentView(root)
    }

    private fun executeCommand(command: String) {
        output.append("\n$ $command\n")

        when (command.lowercase()) {
            "help" -> output.append(
                "Available commands:\nhelp\nclear\nabout\ndate\n"
            )

            "clear" -> output.text = "XpN PERSONAL TERMINAL\n"

            "about" -> output.append(
                "XpN Personal Terminal v1.0\n"
            )

            "date" -> output.append(
                java.text.SimpleDateFormat(
                    "dd-MM-yyyy HH:mm:ss",
                    java.util.Locale.getDefault()
                ).format(java.util.Date()) + "\n"
            )

            "" -> {}

            else -> output.append(
                "Unknown command. Type help.\n"
            )
        }
    }
}

