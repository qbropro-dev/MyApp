package kz.example.myapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val broken = BuildConfig.API_URL.substring(100)  // БАГ
        android.util.Log.d("MyApp", "api tail: $broken")
        setContentView(R.layout.activity_main)
        com.google.firebase.analytics.FirebaseAnalytics.getInstance(this)
            .logEvent("main_screen_opened", null)

        val versionView = findViewById<TextView>(R.id.version)
        versionView.text = getString(
            R.string.version_label,
            BuildConfig.VERSION_NAME,
            BuildConfig.API_URL
        )
        versionView.setOnClickListener {
            val cm = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
            cm.setPrimaryClip(android.content.ClipData.newPlainText("version", versionView.text))
            Toast.makeText(this, R.string.version_copied, Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.crashButton).setOnClickListener {
            throw RuntimeException("Test crash")
        }
    }
}