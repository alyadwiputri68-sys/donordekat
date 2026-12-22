package com.donordekat.app.model

import java.util.Date

/**
 * Respons satu pendonor untuk satu permintaan (satu pendonor = satu respons per permintaan).
 * noHp hanya diisi jika pendonor memilih "Bersedia" (atas persetujuannya).
 */
data class DonorResponse(
    var requestId: String = "",
    var donorId: String = "",
    var namaDonor: String = "",
    var golonganDarah: String = "",
    var noHp: String = "",
    var respons: String = "",
    var createdAt: Date? = null
)
