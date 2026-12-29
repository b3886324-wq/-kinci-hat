package com.ikincihat.android

import android.Manifest
import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.telephony.PhoneStateListener
import android.telephony.TelephonyManager
import android.content.Context
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {
    private lateinit var status: TextView
    private var listener: PhoneStateListener? = null
    private var telephony: TelephonyManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 64, 36, 36)
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(Color.rgb(5, 12, 29))
        }
        val title = TextView(this).apply {
            text = "İKİNCİ HAT"
            textSize = 28f
            setTextColor(Color.WHITE)
        }
        status = TextView(this).apply {
            text = "Arama algılama henüz başlatılmadı."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            setPadding(0, 30, 0, 30)
        }
        val start = Button(this).apply {
            text = "Arama algılamayı başlat"
            setOnClickListener { requestNeededPermissions() }
        }
        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        setContentView(layout)
        telephony = getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
    }

    private fun requestNeededPermissions() {
        val permissions = mutableListOf(Manifest.permission.READ_PHONE_STATE)
        if (Build.VERSION.SDK_INT >= 33) permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        val missing = permissions.filter {
            checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isNotEmpty()) {
            requestPermissions(missing.toTypedArray(), 100)
        } else {
            startListening()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() &&
            grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
            startListening()
        } else {
            status.text = "Telefon izni verilmedi. Ayarlardan izin vermelisin."
        }
    }

    @Suppress("DEPRECATION")
    private fun startListening() {
        if (checkSelfPermission(Manifest.permission.READ_PHONE_STATE) !=
            PackageManager.PERMISSION_GRANTED) return

        listener = object : PhoneStateListener() {
            override fun onCallStateChanged(state: Int, phoneNumber: String?) {
                runOnUiThread {
                    status.text = when (state) {
                        TelephonyManager.CALL_STATE_RINGING ->
                            "Gelen arama algılandı. Sunucu bağlantısı henüz yapılandırılmadı."
                        TelephonyManager.CALL_STATE_OFFHOOK -> "Arama devam ediyor."
                        else -> "Telefon boşta. Gelen arama bekleniyor."
                    }
                }
            }
        }
        telephony?.listen(listener, PhoneStateListener.LISTEN_CALL_STATE)
        status.text = "Arama algılama açık. Bu ilk test sürümüdür."
    }

    @Suppress("DEPRECATION")
    override fun onDestroy() {
        listener?.let { telephony?.listen(it, PhoneStateListener.LISTEN_NONE) }
        super.onDestroy()
    }
}
