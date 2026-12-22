package com.donordekat.app.util

/**
 * Logika pencocokan awal (penyaringan) calon pendonor.
 *
 * Sengaja dibuat tanpa ketergantungan ke Android supaya mudah diuji
 * dengan unit test (lihat BloodMatcherTest).
 *
 * Aturan kompatibilitas sel darah merah (ABO + Rhesus):
 * kunci = golongan darah PENERIMA, nilai = golongan PENDONOR yang boleh masuk penyaringan.
 */
object BloodMatcher {

    private val tabelKompatibel: Map<String, List<String>> = mapOf(
        "O-" to listOf("O-"),
        "O+" to listOf("O+", "O-"),
        "A-" to listOf("A-", "O-"),
        "A+" to listOf("A+", "A-", "O+", "O-"),
        "B-" to listOf("B-", "O-"),
        "B+" to listOf("B+", "B-", "O+", "O-"),
        "AB-" to listOf("AB-", "A-", "B-", "O-"),
        "AB+" to listOf("AB+", "AB-", "A+", "A-", "B+", "B-", "O+", "O-")
    )

    /** Contoh: golonganPendonorYangCocok("A+") -> [A+, A-, O+, O-] */
    fun golonganPendonorYangCocok(golonganPenerima: String): List<String> =
        tabelKompatibel[golonganPenerima] ?: emptyList()

    fun bisaDonorKe(golonganPendonor: String, golonganPenerima: String): Boolean =
        golonganPendonor in golonganPendonorYangCocok(golonganPenerima)

    /** true jika belum pernah donor atau sudah lewat masa jeda minimal. */
    fun sudahLewatMasaJeda(
        tanggalDonorTerakhirMillis: Long?,
        sekarangMillis: Long,
        minimalHari: Int = Constants.MIN_HARI_JEDA_DONOR
    ): Boolean {
        if (tanggalDonorTerakhirMillis == null) return true
        val satuHari = 24L * 60 * 60 * 1000
        val selisihHari = (sekarangMillis - tanggalDonorTerakhirMillis) / satuHari
        return selisihHari >= minimalHari
    }

    /** Data minimum calon pendonor yang dibutuhkan untuk penyaringan. */
    data class Kandidat(
        val uid: String,
        val golonganDarah: String,
        val wilayah: String,
        val bersediaDonor: Boolean,
        val tanggalDonorTerakhirMillis: Long?
    )

    /**
     * Penyaringan bertahap:
     * 1. bukan si pencari donor sendiri
     * 2. status bersedia donor = aktif
     * 3. wilayah sama dengan wilayah permintaan
     * 4. golongan darah kompatibel
     * 5. sudah lewat masa jeda sejak donor terakhir
     */
    fun saring(
        golonganPenerima: String,
        wilayahPermintaan: String,
        pencariId: String,
        kandidat: List<Kandidat>,
        sekarangMillis: Long = System.currentTimeMillis()
    ): List<Kandidat> = kandidat.filter {
        it.uid != pencariId &&
            it.bersediaDonor &&
            it.wilayah.equals(wilayahPermintaan, ignoreCase = true) &&
            bisaDonorKe(it.golonganDarah, golonganPenerima) &&
            sudahLewatMasaJeda(it.tanggalDonorTerakhirMillis, sekarangMillis)
    }
}
