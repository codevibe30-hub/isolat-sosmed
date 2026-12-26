# Isolat Sosmed

Aplikasi **isolat web khusus sosial media**, dibangun atas perintah
pemilik 2026-12-26. Basisnya Isolat Deck v1.0.3 (dashboard Dark
solid minimalis yang sama), tapi preset dan logonya khusus sosmed.
Terpasang berdampingan dengan Isolat Deck dan Muse Deck Switcher
asli; sesinya tidak tersentuh.

- Preset bawaan langsung ada saat install baru, tiap kartu profil
  WebView terisolasi total + persisten sendiri: **Instagram**
  (instagram.com), **TikTok** (tiktok.com), **X** (x.com),
  **Facebook** (facebook.com), **Threads** (threads.net),
  **YouTube** (youtube.com). Ditambahkan sekali jalan saja dengan
  penanda persisten: preset yang dihapus pengguna tidak hidup lagi
  sendiri. Pilihan cepat keenamnya ada di Tambah situs untuk akun
  kedua (nama unik "Instagram 2" dst.), tetap bisa tambah situs
  bebas + bulk 1-100.
- Kartu preset memakai logo asli brand dari sumber resminya
  (apple-touch-icon tiktok.com, x.com, facebook.com; favicon
  youtube.com di s.ytimg.com; ikon resmi listing Play Store
  Instagram/Threads karena favicon instagram.com/threads.net
  hanya 32-64px). Ikon aplikasi adalah komposit keenam logo asli
  itu di latar gelap; logo tidak digambar ulang.
- Keyboard: WebView mengambil fokus sentuh saat diketuk/ditampilkan
  dan inset IME ditangani sendiri (edge-to-edge targetSdk 35);
  popup auth (mis. "Lanjutkan dengan Google") tampil sebagai
  overlay layar penuh di window activity yang sama, plus sinyal
  fokus kolom dari halaman memicu showSoftInput eksplisit. Script
  fokus hanya mengirim sinyal, tidak membaca isi kolom.
- Tambah situs: nama + URL bebas (http/https; tanpa skema otomatis
  https://). Edit nama/URL dan hapus situs bisa. Tambah banyak
  (bulk): nama dasar + URL + jumlah 1-100, penomoran lanjut; tiap
  kartu sesi terpisah termasuk bila URL-nya sama persis (banyak
  akun satu sosmed).
- Dashboard tanpa sidebar, Dark|Light, kategori tambah/edit/hapus/
  drag + kategori Off, switch ON/OFF tiap kartu (OFF mati total:
  WebView dihancurkan, keluar dari watcher/notifikasi/deteksi IP,
  semua OFF = tunnel WireGuard ikut mati, kategori asal balik saat
  ON, sesi tidak dihapus), lampu hijau ON/merah OFF, pin kartu.
- VPN/WireGuard impor .conf + auto-reconnect fail-closed (global
  satu aplikasi), download ke Downloads (foto Pictures/Isolat
  Sosmed, video Movies/Isolat Sosmed), popup Ganti situs, full
  Bahasa Indonesia.
- WebRTC tidak diblokir total; saat VPN diinginkan dipaksa
  relay-only di semua host supaya IP asli tidak bocor lewat
  kandidat host/srflx. Geolocation tetap diblokir. Mikrofon/kamera:
  dialog izin per situs+host.

Package `com.kuro.isolatsosmed`.

Build: GitHub Actions (`.github/workflows/android.yml`) — unit test
+ lint + APK release bertanda tangan kunci rilis Isolat Sosmed
(secret Actions). Lisensi mengikuti basisnya, lihat `LICENSE`.
