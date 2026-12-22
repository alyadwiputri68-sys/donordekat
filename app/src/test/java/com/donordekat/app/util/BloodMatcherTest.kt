package com.donordekat.app.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Unit test logika pencocokan. Jalankan: klik kanan file ini > Run 'BloodMatcherTest'. */
class BloodMatcherTest {

    private val satuHari = 24L * 60 * 60 * 1000
    private val sekarang = 1_800_000_000_000L

    @Test
    fun penerimaAPositif_menerimaA_dan_O() {
        assertEquals(
            listOf("A+", "A-", "O+", "O-"),
            BloodMatcher.golonganPendonorYangCocok("A+")
        )
    }

    @Test
    fun penerimaONegatif_hanyaDariONegatif() {
        assertEquals(listOf("O-"), BloodMatcher.golonganPendonorYangCocok("O-"))
    }

    @Test
    fun penerimaABPositif_menerimaSemuaGolongan() {
        assertEquals(8, BloodMatcher.golonganPendonorYangCocok("AB+").size)
    }

    @Test
    fun pendonorB_tidakBisaKePenerimaA() {
        assertFalse(BloodMatcher.bisaDonorKe("B+", "A+"))
    }

    @Test
    fun masaJeda_kurangDari60Hari_ditolak() {
        assertFalse(BloodMatcher.sudahLewatMasaJeda(sekarang - 30 * satuHari, sekarang))
        assertTrue(BloodMatcher.sudahLewatMasaJeda(sekarang - 60 * satuHari, sekarang))
        assertTrue(BloodMatcher.sudahLewatMasaJeda(null, sekarang))
    }

    @Test
    fun saring_contohKasusBekasiAPositif() {
        val kandidat = listOf(
            BloodMatcher.Kandidat("u1", "O+", "Bekasi", true, null),               // lolos
            BloodMatcher.Kandidat("u2", "A-", "Bekasi", true, null),               // lolos
            BloodMatcher.Kandidat("u3", "B+", "Bekasi", true, null),               // golongan tidak cocok
            BloodMatcher.Kandidat("u4", "O-", "Depok", true, null),                // beda wilayah
            BloodMatcher.Kandidat("u5", "A+", "Bekasi", false, null),              // tidak bersedia
            BloodMatcher.Kandidat("u6", "A+", "Bekasi", true, sekarang - 10 * satuHari), // baru donor
            BloodMatcher.Kandidat("pencari", "A+", "Bekasi", true, null)           // si pencari sendiri
        )
        val hasil = BloodMatcher.saring("A+", "Bekasi", "pencari", kandidat, sekarang)
        assertEquals(listOf("u1", "u2"), hasil.map { it.uid })
    }
}
