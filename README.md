<p align="center">
  <img src="docs/img/banner.png" alt="Pucupucu Music — teman dari Pucupucu" width="100%">
</p>

<p align="center">
  <a href="https://github.com/ky-Mind/pucupucu-music/releases/latest"><img src="https://img.shields.io/github/v/release/ky-Mind/pucupucu-music?style=for-the-badge&label=APK%20Android&color=5c8a45&labelColor=1f1d22&logo=android&logoColor=white" alt="Unduh APK Android"></a>
  <a href="https://music.pucupucu.web.id"><img src="https://img.shields.io/badge/Situs-music.pucupucu.web.id-3d6436?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Situs"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/github/downloads/ky-Mind/pucupucu-music/total?label=unduhan&color=5c8a45" alt="Total unduhan">
  <img src="https://img.shields.io/badge/Android-7.0%2B-3DDC84?logo=android&logoColor=white" alt="Android 7.0+">
  <img src="https://img.shields.io/badge/pembaruan-otomatis-c4615a" alt="Pembaruan otomatis">
  <img src="https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/lisensi-GPL--3.0-5c8a45" alt="GPL-3.0">
</p>

**Pucupucu Music** adalah pemutar musik kecil **tanpa iklan** bergaya piksel — teman dari aplikasi **[Pucupucu](https://github.com/ky-Mind/pucupucu-releases)**. Cari lagu apa pun dari YouTube lalu putar langsung: tanpa akun, tanpa jeda iklan, tanpa batas skip. Untuk **Android, Linux, dan Windows**. Dari dalam Pucupucu, menu **Musik → Pucupucu Music** membuka (atau memasang) pemutar ini langsung.

> [!IMPORTANT]
> **Pucupucu Music adalah versi modifikasi dari [Spotifry](https://github.com/Alnyz/spotifry) karya Alnyz**, dirilis di bawah lisensi [GPL-3.0](LICENSE) yang sama. Perubahan: nama, warna, dan font bergaya Pucupucu, ID aplikasi baru, serta fitur TalkBack, Android Auto, kontrol cast, dan salin log error. Lagu diambil dari YouTube lewat [NewPipe Extractor](https://github.com/TeamNewPipe/NewPipeExtractor) oleh HP atau komputer sendiri. Tidak berafiliasi dengan YouTube, Google, Spotify, maupun Spotifry.

## Sekilas

<p align="center">
  <img src="docs/img/demo.gif" width="260" alt="Demo: berpindah layar di Pucupucu Music">
</p>

<p align="center">
  <img src="site/img/search.webp" width="188" alt="Pencarian">
  <img src="site/img/nowplaying.webp" width="188" alt="Sedang diputar">
  <img src="site/img/lyrics.webp" width="188" alt="Lirik">
  <img src="site/img/equalizer.webp" width="188" alt="Equalizer">
</p>

<sub align="center">Nama dan isi di tangkapan layar hanya contoh.</sub>

## Fitur utama

- **Cari & putar** — lagu, klip, album, artis, dan playlist dari YouTube. Hasil teratas disiapkan sambil kamu mengetik, jadi sekali ketuk lagu langsung main.
- **Artis & album** — semua lagu dan album satu artis dalam satu halaman; putar satu album penuh atau simpan jadi playlist.
- **Musik di HP-mu** — memutar file musik yang sudah ada di ponsel, muncul di Tersimpan dan pencarian. Klip pendek, WAV, rekaman, dan nada dengung disaring (bisa dimunculkan lagi di Pengaturan).
- **Equalizer** — suara siap pakai atau gambar kurva sendiri, dengan visual musik bergerak di belakangnya.
- **Crossfade** — dua lagu menyatu 2–12 detik; kalau ketukannya mirip, disamakan supaya pindahnya mulus.
- **Kecepatan & nada, volume setara, lewati sunyi** — atur per lagu; lagu pelan dikeraskan, intro/outro sunyi dilompati.
- **Lirik** — kata demi kata saat dinyanyikan ([BetterLyrics](https://github.com/better-lyrics/better-lyrics)), atau baris demi baris ([LRCLIB](https://lrclib.net)).
- **Antrean & playlist** — seret untuk urut, geser untuk hapus, acak yang menyebar artis, dan impor playlist publik Spotify dari tautannya.
- **Putar di latar** — jalan terus dengan layar mati; kendalikan dari layar kunci, notifikasi, atau widget layar utama.
- **Rotasi kamu** — menit, putaran, lagu, artis, dan kalender hari mendengarkan — tersimpan di perangkat.
- **Timer tidur, hemat data, offline** — berhenti pelan setelah waktu tertentu, kualitas turun di data seluler, dan lagu yang baru diputar bisa diulang tanpa data.
- **Cadangkan & pulihkan** — playlist, daftar lagu tersimpan, riwayat, dan pengaturan dalam satu `.zip`; pulihkan di HP baru.
- **Tampilan** — terang, gelap, atau ikut HP; hitam pekat; dan warna aksen bebas, termasuk dari wallpaper.
- **Pembaruan otomatis** — aplikasi memberitahu versi baru dan memasangnya; lagu dan playlist tetap aman.

<details>
<summary><b>Fitur lanjutan</b> (320 kbps, lossless, SponsorBlock, pangkas, bagikan…)</summary>

- **320 kbps dari JioSaavn** dan **Lossless (Monochrome)** — mati secara bawaan; bila lagunya cocok, diputar kualitas lebih tinggi (tidak resmi, membaca situs publik mereka).
- **Pangkas** — potong awal/akhir lagu sendiri; obrolan di awal/akhir video musik dipotong otomatis lewat daftar bersama [SponsorBlock](https://sponsor.ajay.app).
- **Bagikan** — kirim lagu atau playlist sebagai tautan, daftar, atau gambar.
- **Log error** — Pengaturan → Tentang → Salin log error menyalin masalah terakhir beserta versi aplikasi & Android, hanya tersimpan di HP.

</details>

## Unduh

### Android

1. Di HP, buka [Rilis](../../releases/latest) dan unduh `pucupucu-music-x.y.z.apk` terbaru.
2. Buka berkasnya. Android menanyakan izin memasang aplikasi — izinkan sekali.
3. Setelah itu aplikasi memberitahu saat ada pembaruan dan memasangnya sendiri. Lagu dan playlist tetap.

Butuh **Android 7.0** atau lebih baru.

### Linux & Windows

Di [Rilis](../../releases/latest), pilih berkas **Pucupucu Music desktop** terbaru.

- **Linux** — unduh `Pucupucu Music-x.y.z-x86_64.AppImage`, beri izin jalan (`chmod +x`), lalu buka. Perlu `mpv` dan `ffmpeg` terpasang.
- **Windows** — unduh `.msi` lalu jalankan.

Aplikasi desktop mirip versi HP: ada Rotasi, lirik, pengaturan suara, bisa memulihkan cadangan dari HP, dan memperbarui diri dari Pengaturan.

> [!NOTE]
> YouTube sesekali mengubah situsnya. Saat itu mematahkan pencarian atau pemutaran, perbaikannya menunggu NewPipe Extractor diperbarui dan rilis Pucupucu Music baru keluar.

## Catatan

- **Gratis & non-komersial.** Perangkat lunak sumber terbuka untuk pemakaian pribadi dan belajar. Tanpa iklan, fitur berbayar, langganan, atau permintaan donasi di dalam aplikasi.
- **Klien, bukan layanan.** Menampilkan konten yang sudah dibuat publik oleh YouTube/YouTube Music, seperti peramban. Semua berjalan di perangkat; aplikasi tidak mengumpulkan data akun atau pribadi.
- **Tidak menampung.** Tidak meng-host, mengunggah, atau membagikan musik/video apa pun. Lagu dialirkan dari server YouTube dan tetap milik pemegang hak ciptanya.
- **Dukung musisinya.** Bila bisa, berlangganan [YouTube Music Premium](https://www.youtube.com/musicpremium) atau [Spotify Premium](https://www.spotify.com/premium/), beli musiknya, atau datang ke konsernya.
- **Tanpa afiliasi.** Tidak berafiliasi dengan YouTube, Google, Spotify, Apple, atau pihak mana pun; semua merek milik pemiliknya.
- **Apa adanya.** Tanpa jaminan apa pun, sesuai [lisensi GPL-3.0](LICENSE).

## Bangun sendiri

```sh
./gradlew assembleRelease     # APK Android
./gradlew :desktop:run        # aplikasi desktop (perlu mpv)
```

Tanpa kunci rilis, build ditandatangani dengan kunci debug-mu. Kunci rilis dibaca dari `~/keys/pucupucu-music-keystore.properties` dan tidak pernah masuk ke repo ini.

## Kredit

Dibangun di atas [Spotifry](https://github.com/Alnyz/spotifry) (Alnyz, GPL-3.0). Terima kasih kepada [NewPipe Extractor](https://github.com/TeamNewPipe/NewPipeExtractor), [Media3/ExoPlayer](https://github.com/androidx/media), [BetterLyrics](https://github.com/better-lyrics/better-lyrics), [LRCLIB](https://lrclib.net), [SponsorBlock](https://sponsor.ajay.app), [Haze](https://github.com/chrisbanes/haze), [Mochy Music](https://github.com/realidkroo/Mochy-Music), dan [AutoEq](https://github.com/jaakkopasanen/AutoEq). Daftar lengkap ada di `licenses/`.

## Lisensi

[GPL-3.0](LICENSE). Pucupucu Music memakai GPL-3.0 karena NewPipe Extractor yang dipakainya ber-GPL-3.0.
