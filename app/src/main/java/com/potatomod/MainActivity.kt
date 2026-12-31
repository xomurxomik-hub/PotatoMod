package com.potatomod

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val gamePackage = "com.catsbit.oxidesurvivalisland"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#121212"))
            setPadding(64, 64, 64, 64)
            gravity = Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "🥔 POTATO MOD"
            textSize = 30f
            setTextColor(Color.WHITE)
        }

        val sub = TextView(this).apply {
            text = "Oxide Survival Island\nОчистка RAM + запуск"
            textSize = 16f
            setTextColor(Color.parseColor("#AAAAAA"))
            gravity = Gravity.CENTER
            setPadding(0, 32, 0, 64)
        }

        val btnPotato = Button(this).apply {
            text = "ВКЛЮЧИТЬ POTATO MODE"
            textSize = 18f
            setOnClickListener {
                clearRam()
                launchGame()
            }
        }

        root.addView(title)
        root.addView(sub)
        root.addView(btnPotato)

        setContentView(root)
    }

    private fun clearRam() {
        val am = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            am.killBackgroundProcesses(gamePackage)
        }
        cacheDir.deleteRecursively()
        Toast.makeText(this, "RAM очищена. Запускаю...", Toast.LENGTH_SHORT).show()
    }

    private fun launchGame() {
        val intent = packageManager.getLaunchIntentForPackage(gamePackage)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } else {
            try {
                startActivity(Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=$gamePackage")))
            } catch (e: Exception) {
                Toast.makeText(this, "Oxide не установлен", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
