package com.ornek.cihazyoneticisi

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dpm: DevicePolicyManager
    private lateinit var compName: ComponentName
    private var isCameraDisabled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        compName = ComponentName(this, MyDeviceAdminReceiver::class.java)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }

        val btnIzin = Button(this).apply {
            text = "1. Cihaz Yöneticisi İzni Ver"
            setOnClickListener {
                if (!dpm.isAdminActive(compName)) {
                    val intent = Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN).apply {
                        putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, compName)
                        putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION, "Tüm kilitleme yetkileri için onay verin.")
                    }
                    startActivity(intent)
                } else {
                    Toast.makeText(context, "Yetki zaten aktif!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val btnKilitle = Button(this).apply {
            text = "2. Ekranı Hemen Kilitle"
            setOnClickListener {
                if (checkAdmin()) dpm.lockNow()
            }
        }

        val btnKamera = Button(this).apply {
            text = "3. Kamerayı Kapat / Aç"
            setOnClickListener {
                if (checkAdmin()) {
                    isCameraDisabled = !isCameraDisabled
                    dpm.setCameraDisabled(compName, isCameraDisabled)
                    val durum = if (isCameraDisabled) "Kamera Devre Dışı Bırakıldı" else "Kamera Tekrar Açıldı"
                    Toast.makeText(context, durum, Toast.LENGTH_SHORT).show()
                }
            }
        }

        val btnSifirla = Button(this).apply {
            text = "4. Cihazı Sıfırla (DİKKAT: Verileri Siler)"
            setOnClickListener {
                if (checkAdmin()) {
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Kritik Uyarı!")
                        .setMessage("Bu işlem telefonu fabrika ayarlarına döndürür ve TÜM VERİLERİ SİLER. Emin misiniz?")
                        .setPositiveButton("Evet, Sıfırla") { _, _ ->
                            dpm.wipeData(0)
                        }
                        .setNegativeButton("İptal", null)
                        .show()
                }
            }
        }

        layout.addView(btnIzin)
        layout.addView(btnKilitle)
        layout.addView(btnKamera)
        layout.addView(btnSifirla)

        setContentView(layout)
    }

    private fun checkAdmin(): Boolean {
        if (!dpm.isAdminActive(compName)) {
            Toast.makeText(this, "Önce 1. butondan izin vermelisiniz!", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}
