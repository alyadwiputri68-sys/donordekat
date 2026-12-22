package com.donordekat.app.model

import java.util.Date

/** Kotak masuk notifikasi untuk pendonor. */
data class AppNotification(
    var id: String = "",
    var userId: String = "",
    var requestId: String = "",
    var judul: String = "",
    var pesan: String = "",
    // sudah dimunculkan sebagai notifikasi di HP?
    var sudahDitampilkan: Boolean = false,
    // sudah dibuka pengguna di halaman Notifikasi?
    var sudahDibaca: Boolean = false,
    var createdAt: Date? = null
)
