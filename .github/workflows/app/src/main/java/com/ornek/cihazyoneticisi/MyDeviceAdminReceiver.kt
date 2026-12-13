package com.ornek.cihazyoneticisi

import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class MyDeviceAdminReceiver : DeviceAdminReceiver() {
    override fun onEnabled(context: Context, intent: Intent) {
        Toast.makeText(context, "Tüm Cihaz Yöneticisi Yetkileri Aktif!", Toast.LENGTH_SHORT).show()
    }

    override fun onDisabled(context: Context, intent: Intent) {
        Toast.makeText(context, "Cihaz Yöneticisi Yetkisi Kaldırıldı!", Toast.LENGTH_SHORT).show()
    }
}
