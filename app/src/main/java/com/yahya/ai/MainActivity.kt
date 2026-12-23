package com.yahya.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(18, 25, 40)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(18, 25, 40))

        val title = TextView(this)
        title.text = "YAHYA AI"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        title.setPadding(0, 30, 0, 20)

        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "مدرس الشهادة السودانية الذكي"
        subtitle.textSize = 20f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        layout.addView(subtitle)

        val chat = TextView(this)
        chat.text = """
            
            مرحباً بك في YAHYA AI
            
            اسألني عن أي مادة من مواد الشهادة السودانية.
            
            سأساعدك في فهم الأسئلة وحلها.
            
            قريباً: الذكاء الاصطناعي المحلي والبحث في الكتب.
        """.trimIndent()

        chat.textSize = 18f
        chat.setTextColor(Color.WHITE)
        chat.setPadding(20, 40, 20, 40)

        layout.addView(chat)

        val input = EditText(this)
        input.hint = "اكتب سؤالك هنا..."
        input.textSize = 18f
        input.setTextColor(Color.BLACK)
        input.setHintTextColor(Color.GRAY)
        input.setBackgroundColor(Color.WHITE)

        layout.addView(input)

        val button = Button(this)
        button.text = "إرسال السؤال"

        button.setOnClickListener {
            val question = input.text.toString()

            if (question.isNotBlank()) {
                Toast.makeText(
                    this,
                    "تم استلام السؤال: $question",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(button)

        setContentView(layout)
    }
}
