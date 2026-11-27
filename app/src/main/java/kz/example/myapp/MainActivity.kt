package kz.example.myapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        com.google.firebase.analytics.FirebaseAnalytics.getInstance(this)
            .logEvent("main_screen_opened", null)

        findViewById<TextView>(R.id.version).text =
            "Нұсқа: ${BuildConfig.VERSION_NAME}\n${BuildConfig.API_URL}"

        findViewById<Button>(R.id.crashButton).setOnClickListener {
            throw RuntimeException("Test crash")
        }
    }}

