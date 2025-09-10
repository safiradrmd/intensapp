# AuthScreens (Android Studio)

Tiga halaman: **Register**, **Login**, **Homepage**. Dibangun dengan Kotlin + Material.

## Cara Buka
1. Ekstrak ZIP ini.
2. Buka Android Studio → *File > Open* → pilih folder `AuthScreens`.
3. Tunggu Gradle sync selesai lalu *Run* di emulator/perangkat.

## Alur
- Register menyimpan data `username`, `email`, `phone`, `password` di `SharedPreferences`.
- Login memvalidasi terhadap data tersimpan dan opsi **Remember Me**.
- Homepage menampilkan salam dan status email/phone.
- Menu **Logout** di pojok kanan atas.

> Catatan: Ini contoh lokal tanpa backend, cocok untuk prototipe/mockup.