# DonorDekat

Aplikasi Android (Kotlin + XML) untuk mencari pendonor darah berdasarkan golongan darah dan wilayah.
Versi ini **tanpa Firebase**: semua data (akun, permintaan, respons, notifikasi) disimpan lokal di HP
(SharedPreferences, format JSON), jadi tidak butuh internet dan tidak butuh konfigurasi apa pun.

## Cara menjalankan

1. Buka folder `DonorDekat` di Android Studio (File > Open), lalu Sync Gradle.
2. Jalankan di emulator/HP (Android 8.0+).

## Akun admin bawaan

- Email: `admin@donordekat.com`
- Password: `admin123`

Login dengan akun ini untuk masuk ke dasbor admin. Akun lain didaftarkan lewat tombol **Daftar**
dan selalu berperan sebagai pengguna biasa.

## Akun contoh untuk simulasi

Dua akun ini juga dibuat otomatis (password keduanya `123456`):

| Peran | Email | Data |
|---|---|---|
| Pencari donor | `pencari@test.com` | B+, Bekasi |
| Calon pendonor | `donor@test.com` | O+, Bekasi, bersedia donor |

Simulasi: login pencari, buat permintaan golongan **A+** wilayah **Bekasi**; login admin lalu **Setujui**;
login `donor@test.com` untuk melihat notifikasi dan menekan **Bersedia**.

Untuk mengganti email/password admin, ubah `ADMIN_EMAIL` dan `ADMIN_PASSWORD` di
`app/src/main/java/com/donordekat/app/data/LocalDb.kt`, lalu hapus data aplikasi (atau uninstall)
agar akun admin dibuat ulang.

## Catatan

- Data hanya ada di satu HP. Pengguna di HP lain tidak terhubung.
- Untuk uji alur lengkap di satu HP: daftar 2 akun pengguna (mis. pencari dan pendonor di wilayah dan
  golongan darah yang cocok), buat permintaan dari akun pencari, logout, login admin lalu **Setujui**,
  kemudian login sebagai pendonor untuk melihat notifikasi dan merespons.
- Password disimpan sebagai hash SHA-256. Ini cukup untuk demo, bukan untuk produksi.

## Struktur kode

```
app/src/main/java/com/donordekat/app/
├── data/         LocalDb (penyimpanan lokal, login, sesi, pengamat perubahan)
├── model/        User, DonorRequest, DonorResponse, AppNotification
├── matching/     MatchingService (pencocokan otomatis saat admin menyetujui)
├── notif/        NotificationHelper, NotificationWorker
├── util/         Constants, BloodMatcher, SessionHelper, Format
└── ui/           auth, user, admin, detail, adapter
```
