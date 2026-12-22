package com.donordekat.app.util

import android.app.Activity
import android.content.Intent
import com.donordekat.app.data.LocalDb
import com.donordekat.app.notif.NotificationWorker
import com.donordekat.app.ui.admin.AdminActivity
import com.donordekat.app.ui.auth.LoginActivity
import com.donordekat.app.ui.user.MainActivity

/** Mengatur ke mana pengguna diarahkan setelah login, dan proses logout. */
object SessionHelper {

    fun arahkanSesuaiRole(activity: Activity) {
        val user = LocalDb.uidLogin?.let { LocalDb.pengguna(it) }
        if (user == null) {
            LocalDb.keluar()
            bukaHalaman(activity, LoginActivity::class.java)
            return
        }
        val tujuan = if (user.role == Constants.ROLE_ADMIN) {
            AdminActivity::class.java
        } else {
            MainActivity::class.java
        }
        bukaHalaman(activity, tujuan)
    }

    fun logout(activity: Activity) {
        NotificationWorker.batalkan(activity)
        LocalDb.keluar()
        bukaHalaman(activity, LoginActivity::class.java)
    }

    private fun bukaHalaman(activity: Activity, tujuan: Class<*>) {
        val intent = Intent(activity, tujuan).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        activity.startActivity(intent)
        activity.finish()
    }
}
