package com.donordekat.app.util

/**
 * Semua nilai tetap (status, daftar pilihan) dikumpulkan di sini
 * supaya tidak ada salah ketik di banyak tempat.
 */
object Constants {
    // Peran pengguna
    const val ROLE_USER = "user"
    const val ROLE_ADMIN = "admin"

    // Status permintaan donor
    const val STATUS_MENUNGGU = "MENUNGGU_VERIFIKASI"
    const val STATUS_DISETUJUI = "DISETUJUI"
    const val STATUS_DITOLAK = "DITOLAK"
    const val STATUS_TERPENUHI = "TERPENUHI"
    const val STATUS_DITUTUP = "DITUTUP"

    // Respons pendonor
    const val RESPON_BERSEDIA = "BERSEDIA"
    const val RESPON_TIDAK = "TIDAK_BERSEDIA"

    // Kunci data yang dikirim antar-Activity
    const val EXTRA_REQUEST_ID = "extra_request_id"

    /**
     * Jeda minimal (hari) sejak donor terakhir agar masuk penyaringan awal.
     * Sesuaikan dengan ketentuan PMI / fasilitas kesehatan yang berlaku.
     */
    const val MIN_HARI_JEDA_DONOR = 60

    val GOLONGAN_DARAH = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    // Daftar wilayah (kota/kabupaten). Boleh ditambah sesuai kebutuhan.
    val WILAYAH = listOf(
        "Jakarta Pusat", "Jakarta Utara", "Jakarta Barat", "Jakarta Selatan", "Jakarta Timur",
        "Bekasi", "Bogor", "Depok", "Tangerang", "Tangerang Selatan",
        "Bandung", "Semarang", "Yogyakarta", "Surabaya", "Malang",
        "Medan", "Palembang", "Lampung", "Makassar", "Denpasar"
    )

    fun labelStatus(status: String): String = when (status) {
        STATUS_MENUNGGU -> "Menunggu Verifikasi"
        STATUS_DISETUJUI -> "Disetujui - Mencari Pendonor"
        STATUS_DITOLAK -> "Ditolak"
        STATUS_TERPENUHI -> "Terpenuhi"
        STATUS_DITUTUP -> "Ditutup"
        else -> status
    }
}
