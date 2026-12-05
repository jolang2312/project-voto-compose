# ProjectVoto Compose App

Aplikasi mobile multi-layar berbasis Kotlin & Jetpack Compose (Material 3) dengan sistem navigasi tab interaktif dan layar autentikasi.

## Fitur Utama
- **Navigasi Multi-Layar:** Perpindahan antar 4 layar utama berbasis state di MainAppScreen.
- **Layar Login Terintegrasi:** Antarmuka masuk pengguna yang responsif di Compose.
- **Desain Material 3:** Konsistensi tema warna dan tipografi di seluruh komponen UI.

## Tech Stack
- **Bahasa & Framework:** Kotlin, Jetpack Compose (Material 3)
- **Database / Backend:** Local UI State
- **Autentikasi & Tools:** Material Components, AppCompat, Compose Navigation State

## Struktur Projek
```text
ProjectVoto/
├── app/src/main/java/com/example/projectvoto/
│   ├── MainActivity.kt         # Komponen MainAppScreen & layar utama
│   └── ui/theme/               # Color, Theme, Type
└── build.gradle.kts
```

## Cara Menjalankan / Build
1. Buka folder projek menggunakan **Android Studio**.
2. Tunggu hingga proses **Gradle Sync** selesai mengunduh seluruh dependensi.
3. Pilih emulator Android atau perangkat fisik (USB Debugging aktif), lalu klik **Run (`Shift + F10`)** atau jalankan:
   ```bash
   ./gradlew assembleDebug
   ```
