package com.donordekat.app.util

import android.content.Context
import androidx.core.content.ContextCompat
import com.donordekat.app.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val localeIndonesia: Locale = Locale.forLanguageTag("id-ID")

fun Date?.keTeks(): String =
    if (this == null) "-" else SimpleDateFormat("dd MMM yyyy, HH:mm", localeIndonesia).format(this)

fun Date.keTanggal(): String = SimpleDateFormat("dd MMMM yyyy", localeIndonesia).format(this)

fun warnaStatus(context: Context, status: String): Int {
    val res = when (status) {
        Constants.STATUS_MENUNGGU -> R.color.status_menunggu
        Constants.STATUS_DISETUJUI -> R.color.status_disetujui
        Constants.STATUS_DITOLAK -> R.color.status_ditolak
        Constants.STATUS_TERPENUHI -> R.color.status_terpenuhi
        else -> R.color.status_ditutup
    }
    return ContextCompat.getColor(context, res)
}

/** Warna teks label status: gelap di atas kuning (Menunggu) agar tetap terbaca, putih untuk lainnya. */
fun warnaTeksStatus(context: Context, status: String): Int = ContextCompat.getColor(
    context, if (status == Constants.STATUS_MENUNGGU) R.color.hitam else R.color.putih
)
