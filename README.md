# Isolat Deck

Varian **Isolat Web** dari Muse Deck Switcher v1.1.11 (basis Android
yang sama, tampilan Dark solid minimalis yang sama, logo yang sama),
dibangun atas perintah pemilik 2026-12-26: kartu bukan akun Muse,
melainkan **situs terisolasi** dengan URL target web yang diisi
sendiri oleh pengguna.

- Preset bawaan (v1.0.1): Claude (claude.ai), ChatGPT
  (chatgpt.com), Gemini (gemini.google.com) langsung ada sebagai
  kartu terisolasi sendiri. Ditambahkan sekali jalan saja:
  install-over tidak menimpa situs lama dan tidak menduplikat host
  yang sudah ada, dan preset yang dihapus pengguna tidak hidup
  lagi sendiri. Pilihan cepat Claude/ChatGPT/Gemini juga ada di
  Tambah situs untuk akun kedua. Kartu preset memakai logo
  asli brand dari domain resminya (claude.ai apple-touch-icon,
  chatgpt.com favicon-180, ikon manifest gemini.google.com di
  gstatic), dan ikon aplikasi adalah komposit ketiga logo asli
  itu di latar gelap.
- Keyboard (v1.0.2): WebView mengambil fokus sentuh saat
  diketuk/ditampilkan dan inset IME ditangani sendiri
  (edge-to-edge targetSdk 35), jadi mengetuk kolom input
  memunculkan keyboard dan kolomnya tidak ketutup bar bawah.
- Keyboard popup login (v1.0.3): popup auth (mis. "Lanjutkan
  dengan Google") tidak lagi di AlertDialog (window terpisah,
  IME tidak nyambung ke WebView di sebagian perangkat) melainkan
  overlay layar penuh di window activity yang sama, plus sinyal
  fokus kolom dari halaman memicu showSoftInput eksplisit.
  Script fokus hanya mengirim sinyal, tidak membaca isi kolom.
- Tambah situs: nama + URL bebas (http/https; tanpa skema otomatis
  https://). Edit nama/URL dan hapus situs bisa.
- Tambah banyak (bulk): nama dasar + URL + jumlah 1-100, penomoran
  lanjut; tiap kartu profil WebView terisolasi total + persisten
  sendiri, termasuk bila URL-nya sama persis (banyak akun satu situs).
- Dashboard tanpa sidebar, Dark|Light, kategori tambah/edit/hapus/drag
  + kategori Off, switch ON/OFF tiap kartu (OFF mati total: WebView
  dihancurkan, keluar dari watcher/notifikasi/deteksi IP, semua OFF =
  tunnel WireGuard ikut mati, kategori asal balik saat ON, sesi tidak
  dihapus), lampu hijau ON/merah OFF, pin kartu.
- VPN/WireGuard impor .conf + auto-reconnect fail-closed (global satu
  aplikasi), download ke Downloads (foto Pictures/Isolat Deck, video
  Movies/Isolat Deck), popup Ganti situs, full Bahasa Indonesia.
- WebRTC tidak diblokir total (situs bebas tetap jalan); saat VPN
  diinginkan dipaksa relay-only di semua host supaya IP asli tidak
  bocor lewat kandidat host/srflx. Geolocation tetap diblokir.
  Mikrofon/kamera: dialog izin per situs+host.
- Fungsi khusus Muse (Weekly/Bonus, Broadcast, channel Laporan,
  Repo/Skill, Auto approve, Gmail di kartu, cookie impor, autofill
  email, watcher pesan/approval) tidak ditampilkan dan tidak
  dijalankan di varian ini.

Package `com.kuro.isolatdeck` — terpasang berdampingan dengan Muse
Deck Switcher asli, sesinya tidak tersentuh.

Build: GitHub Actions (`.github/workflows/android.yml`) — unit test +
lint + APK release bertanda tangan kunci rilis Isolat Deck (secret
Actions). Lisensi mengikuti basisnya, lihat `LICENSE`.
