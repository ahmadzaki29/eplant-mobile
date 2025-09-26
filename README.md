# EPlant – Mobile Ecommerce (Tanaman, Pot, Pupuk)

Aplikasi Android untuk katalog dan pembelian produk seputar tanaman: tanaman hias, pot, dan pupuk. Dibangun dengan Android (Java), Material Components, Firebase (Auth & Realtime Database), Retrofit, dan Picasso.

## Fitur Utama
- Kategori: Tanaman, Pot, Pupuk
- Halaman detail produk (gambar, deskripsi)
- Login menggunakan Firebase Auth
- Integrasi Firebase Database (data/user)
- Memuat gambar produk via Picasso

## Persyaratan
- Android Studio (Giraffe/lebih baru)
- JDK 17 (disarankan untuk AGP 8.1.4)
- Android SDK 34
- Koneksi internet (sinkronisasi Gradle dan Firebase)

## Menjalankan Proyek
1. Buka Android Studio → Open → pilih folder `daftar`.
2. Pastikan Gradle Sync sukses.
3. Jalankan pada emulator/perangkat fisik.

## Konfigurasi Firebase
- File `app/google-services.json` sudah ada. Pastikan:
  - `applicationId`/`package`: `com.uas.daftar` terdaftar di Firebase Project Anda.
  - Jika menggunakan fitur yang butuh SHA-1 (mis. Phone Auth), tambahkan SHA-1 dari keystore debug/release di Firebase Console.

## Struktur Proyek (ringkas)
- `app/src/main/java` — kode Java Activity, API, dsb.
- `app/src/main/res` — resource (layout, drawable, values).
- `app/build.gradle.kts` — konfigurasi modul (compileSdk, dependencies, dll.).
- `build.gradle.kts` — konfigurasi level root + plugin Google Services.
- `gradle/wrapper` — Gradle wrapper.

## Dependensi Utama
- AppCompat, Material Components, ConstraintLayout
- Firebase Auth `22.3.0`, Firebase Database `20.3.0`
- Retrofit `2.9.0` + Gson Converter `2.9.0`
- Picasso `2.71828`

## Catatan Tema/UI
- Tema aplikasi: `Theme.Daftar` (Material3) dengan beberapa layar lama memakai `AppTheme`/`MyAppTheme` (AppCompat). Keduanya tetap buildable. Anda bisa menyatukan tema ke Material3 bila diinginkan.

## Build via Gradle CLI (opsional)
```bash
# Windows
./gradlew.bat assembleDebug

# macOS/Linux
./gradlew assembleDebug
```
APK akan berada di `app/build/outputs/apk/debug/app-debug.apk`.

## GitHub: Inisialisasi & Push
Gantilah `YOUR_GITHUB_USERNAME` dan `REPO_NAME` sesuai akun Anda.
```bash
cd daftar
# Inisialisasi repository
git init

# Tambahkan remote GitHub (buat repo kosong di GitHub terlebih dahulu)
git remote add origin https://github.com/YOUR_GITHUB_USERNAME/REPO_NAME.git

# Tambahkan file dan commit awal
git add .
git commit -m "Initial commit: EPlant Android app"

# Push ke branch main (buat main bila perlu)
git branch -M main
git push -u origin main
```

## Lisensi
Tuliskan lisensi proyek Anda di sini (mis. MIT/Apache-2.0) atau hapus bagian ini bila tidak diperlukan.
