package com.donordekat.app.model

import com.donordekat.app.util.Constants
import java.util.Date

/** Data akun pengguna (disimpan lokal di HP). */
data class User(
    var uid: String = "",
    var nama: String = "",
    var email: String = "",
    var noHp: String = "",
    var golonganDarah: String = "",
    var wilayah: String = "",
    var role: String = Constants.ROLE_USER,
    var bersediaDonor: Boolean = true,
    var tanggalDonorTerakhir: Date? = null,
    var createdAt: Date? = null,
    // SHA-256 dari password (password asli tidak disimpan)
    var passwordHash: String = ""
)
