# TUBES-PBO
Final Project of Object Orientedd Programming
# FURNIFY: Furniture Discovery & Shopping Platform

Aplikasi web untuk mencari, membandingkan, dan membeli furnitur (pembayaran berupa simulasi). Proyek Tugas Besar 2 mata kuliah Pemrograman Berorientasi Objek, S1 Sains Data, Universitas Telkom, 2026/2027.

## Fitur

Daftar berikut adalah rancangan fitur. Centang yang sudah selesai dan teruji.

- [ ] Katalog furnitur
- [ ] Pencarian dan filter (kata kunci, kategori, harga)
- [ ] Room Inspiration Collection
- [ ] Perbandingan produk
- [ ] Wishlist
- [ ] Keranjang belanja
- [ ] Pesanan dan simulasi pembayaran (Virtual Account, E-Wallet)
- [ ] Riwayat dan pelacakan pesanan
- [ ] Profil pelanggan

## Teknologi

- Java (JDK 8 atau lebih baru)
- Servlet, JSP, JSTL 1.2
- Apache Tomcat 9
- MySQL/MariaDB (XAMPP)
- MySQL Connector/J 8

## Arsitektur

Aplikasi memakai pola Model-View-Controller (MVC).

```
Browser -> Servlet (Controller) -> Service/DAO (Model) -> MySQL
Browser <- JSP (View) <- Servlet
```

## Struktur Proyek

```
Furnify/
├── database/furnify.sql
├── src/java/
│   ├── config/        # koneksi basis data
│   ├── model/         # kelas entitas dan interface
│   ├── dao/           # akses data
│   ├── service/       # pencarian dan rekomendasi
│   └── controller/    # servlet
└── web/WEB-INF/
    ├── views/         # halaman JSP
    └── lib/           # JAR pendukung
```

## Cara Menjalankan

1. Clone repository ini.
   ```bash
   git clone https://github.com/[username]/[nama-repo].git
   ```
2. Jalankan MySQL melalui XAMPP Control Panel. Apache diperlukan jika ingin membuka phpMyAdmin.
3. Impor `database/furnify.sql` melalui phpMyAdmin.
4. Sesuaikan URL, username, dan password di `config/Koneksi.java`. Bawaan XAMPP adalah user `root` tanpa password.
5. Pastikan MySQL Connector/J dan JSTL 1.2 ada di `web/WEB-INF/lib`.
6. Deploy proyek ke Tomcat 9.
7. Buka `http://localhost:8080/Furnify/katalog`.

## Penerapan Konsep OOP

| Konsep | Penerapan |
| --- | --- |
| Abstraksi | `Payment` (abstract), `Displayable`, `Stockable` |
| Pewarisan | `VirtualAccount` dan `EWallet` mewarisi `Payment` |
| Enkapsulasi | Atribut private dengan getter dan setter |
| Polimorfisme | Override `getPaymentReceipt()` dan method interface |

## Tim (Kelompok 8)

| Nama | Tanggung Jawab |
| --- | --- |
| Maghfira Noura Errahma | Profil, wishlist, keranjang, pemesanan |
| Jeff Raymond Santoso | Katalog, pencarian, riwayat dan pelacakan pesanan |
| Nurul Inayah | Inspirasi ruangan, perbandingan, pembayaran |
