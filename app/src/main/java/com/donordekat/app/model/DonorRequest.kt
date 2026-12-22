package com.donordekat.app.model

import com.donordekat.app.util.Constants
import java.util.Date

/** Satu permintaan donor darah. */
data class DonorRequest(
    var id: String = "",
    var pencariId: String = "",
    var namaPencari: String = "",
    var kontakPencari: String = "",
    var namaPasien: String = "",
    var golonganDarah: String = "",
    var jumlahKantong: Int = 1,
    var wilayah: String = "",
    var rumahSakit: String = "",
    var catatan: String = "",
    var status: String = Constants.STATUS_MENUNGGU,
    var alasanPenolakan: String = "",
    // UID pendonor yang lolos pencocokan (diisi saat admin menyetujui)
    var donorDicocokkan: List<String> = emptyList(),
    var jumlahDonorDicocokkan: Int = 0,
    var createdAt: Date? = null,
    var updatedAt: Date? = null
)
