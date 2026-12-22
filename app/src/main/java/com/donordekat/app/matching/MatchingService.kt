package com.donordekat.app.matching

import com.donordekat.app.data.LocalDb
import com.donordekat.app.model.DonorRequest
import com.donordekat.app.util.BloodMatcher
import com.donordekat.app.util.Constants

/**
 * Sistem pencocokan otomatis. Dijalankan saat admin menekan "Setujui".
 *
 * Alur:
 * 1. Tentukan golongan darah pendonor yang kompatibel (BloodMatcher).
 * 2. Ambil pengguna di wilayah yang sama, bersedia donor, golongan kompatibel.
 * 3. Saring lagi (bukan pencari sendiri, masa jeda donor).
 * 4. Buat notifikasi untuk tiap calon pendonor, lalu ubah status permintaan menjadi DISETUJUI.
 */
class MatchingService {

    fun setujuiDanCocokkan(
        permintaan: DonorRequest,
        onBerhasil: (jumlahPendonor: Int) -> Unit,
        onGagal: (Exception) -> Unit
    ) {
        val golonganCocok = BloodMatcher.golonganPendonorYangCocok(permintaan.golonganDarah)
        if (golonganCocok.isEmpty()) {
            onGagal(IllegalArgumentException("Golongan darah tidak dikenali: ${permintaan.golonganDarah}"))
            return
        }

        try {
            val kandidat = LocalDb.semuaPengguna()
                .filter {
                    it.role == Constants.ROLE_USER &&
                        it.wilayah == permintaan.wilayah &&
                        it.bersediaDonor &&
                        it.golonganDarah in golonganCocok
                }
                .map { u ->
                    BloodMatcher.Kandidat(
                        uid = u.uid,
                        golonganDarah = u.golonganDarah,
                        wilayah = u.wilayah,
                        bersediaDonor = u.bersediaDonor,
                        tanggalDonorTerakhirMillis = u.tanggalDonorTerakhir?.time
                    )
                }

            val lolos = BloodMatcher.saring(
                golonganPenerima = permintaan.golonganDarah,
                wilayahPermintaan = permintaan.wilayah,
                pencariId = permintaan.pencariId,
                kandidat = kandidat
            )

            val pesan = "Ada permintaan donor darah di wilayah ${permintaan.wilayah}. " +
                "Golongan darah yang dibutuhkan ${permintaan.golonganDarah} " +
                "(${permintaan.jumlahKantong} kantong) di ${permintaan.rumahSakit}."

            LocalDb.setujui(
                id = permintaan.id,
                uidPendonor = lolos.map { it.uid },
                judul = "DonorDekat: Dibutuhkan ${permintaan.golonganDarah}",
                pesan = pesan
            )
            onBerhasil(lolos.size)
        } catch (e: Exception) {
            onGagal(e)
        }
    }
}
