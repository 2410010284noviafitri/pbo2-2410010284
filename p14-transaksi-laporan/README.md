# Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan

Mata Kuliah: Pemrograman Berbasis Objek 2 (TIF1508)

Materi: eksekusi transaksi lewat service, laporan daftar (`JOIN`, filter, ekspor CSV, cetak PDF) dan laporan rekap (`GROUP BY`), unit test (`EksporCsvTest`, `FormatTest`, `ValidatorTest`, dan pengujian service), serta pengamatan uji kegunaan pada proyek `p14-transaksi-laporan` (SiPerpus) dan konteks kelompok ArenaBook.

## Jawaban Eksperimen

### Eksperimen Praktikum 6 (SiPerpus)

1. **`IS NULL` diubah menjadi `= NULL` pada `jumlahAktif` di `PeminjamanDaoJdbc.java`**
   Tidak memunculkan `SQLException`, dan tabel **Belum Kembali** tetap tampil. Namun secara SQL, perbandingan `= NULL` tidak mendeteksi nilai `NULL`, sehingga hitungan pinjaman aktif berpotensi keliru (cenderung `0`) dan batas pinjam bisa terlewati. Kode dikembalikan ke `AND tanggal_kembali IS NULL`.
2. **Uji batas pinjam ke anggota yang sama (Siti Rahmah)**
   Tercatat 3 transaksi aktif (`Dipinjam`, No. 9–11) untuk `BD-001 Sistem Basis Data`, lalu percobaan berikutnya memunculkan peringatan *"Stok buku 'Sistem Basis Data' sedang habis."* (dialog batas maksimal pinjam khusus belum sempat terlihat karena stok buku yang sama sudah habis; perlu diuji ulang dengan buku lain yang masih tersedia).
3. **Pengembalian lewat jatuh tempo & cek stok di tab `Buku`**
   Pengembalian **Core Java Fundamentals** (`PBO-001`) milik Nur Aisyah berhasil dengan denda **Rp102.000**, dan jumlah di tabel **Belum Kembali** turun dari **4** menjadi **3 buku belum kembali**. Perubahan stok `+1` di tab `Buku` perlu diverifikasi langsung pada tangkapan layar setelah pindah tab (serta sisa pinjaman uji coba dirapikan bila perlu).

### Eksperimen Tugas 2 (SiPerpus)

1. **Filter `01/09/2026`–`30/09/2026`, status `Terlambat`**
   Muncul 3 baris peminjaman berstatus `Terlambat` (NPM `24100...` — Ahmad, Rizky, Budi) dengan ringkasan `3 transaksi, total denda Rp0`. Hasil bisa berbeda di hari lain karena perhitungan keterlambatan dibandingkan dengan tanggal hari ini.
2. **Ekspor CSV & `SUM` di Excel**
   File `daftar_peminjaman` berhasil diekspor dan dibuka di Excel. Kolom tanggal sempat tampil `#########` sebelum dilebarkan, lalu terbaca normal (`18/09/2026`, `22/09/2026`, `02/10/2026`), dan rumus `=SUM(I2:I4)` menghasilkan `0`.
3. **Cetak ke Microsoft Print to PDF**
   Berhasil tercetak (1 halaman). Footer `Halaman 1` tampil jelas, sedangkan judul `SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/...` agak terpotong di ujung kanan dan beberapa kolom tabel tampak rapat.

## Pertanyaan Refleksi

1. **Mengapa laporan memerlukan `JOIN` walaupun tabel peminjaman sudah menyimpan `anggota_id` dan `buku_id`?**
   Pada konteks kelompok ArenaBook, tabel `reservasi` menyimpan *foreign key* seperti `pelanggan_id` dan `lapangan_id` demi normalisasi data. Untuk menampilkan **Daftar Reservasi** dan **Rekap per Lapangan**, Admin tetap memerlukan informasi kontekstual (nama pelanggan, nomor telepon, nama lapangan, jenis olahraga) dari tabel `pelanggan` dan `lapangan`, sehingga `JOIN` diperlukan.
2. **Mengapa kolom Denda disimpan sebagai angka di `TableModel`, bukan teks `Rp3.000`?**
   Seperti kolom numerik pada `BarisReservasiTableModel` dan `RekapLapanganTableModel` (`Long.class` / `double`), penyimpanan angka memudahkan pengurutan, agregasi/penjumlahan (seperti `SUM` di Excel atau total `DIKONFIRMASI`), dan ekspor CSV. Format mata uang (`Format.rupiah`) cukup diatur di *renderer* tampilan.
3. **Apa yang dapat terjadi jika fasilitator langsung menunjukkan tombol kepada peserta?**
   Pada uji kegunaan antarkelompok ArenaBook (yang memakai skenario tanpa menyebut tombol), bantuan langsung membuat hasil tidak mencerminkan penemuan alur secara mandiri. Masalah pada label, tata letak `PanelReservasi`/`PanelLaporan`, atau alur alternatif 2a–8b berisiko terlewat sehingga skor keparahan dan prioritas perbaikan menjadi bias.
4. **Temuan uji kegunaan mana yang paling mengejutkan bagi kelompok Anda?**
   *Belum dapat ditetapkan dari hasil uji asli karena uji kegunaan antarkelompok ArenaBook belum selesai; wajib diisi setelah lembar observasi P1–P3/dst. terisi tanpa dikarang.*
5. **Mengapa pencatatan peminjaman dan pengurangan stok idealnya dijalankan dalam satu transaksi database?**
   Untuk menjaga atomisitas dan konsistensi data (`COMMIT` jika semua sukses, `ROLLBACK` bila ada kegagalan di tengah). Di ArenaBook, pola ini tercermin pada transaksi `ReservasiDaoJdbc` (`setAutoCommit(false)`/`commit()`/`rollback()`) dan `simpanPembayaran` yang menyimpan pembayaran sekaligus memperbarui status reservasi agar tidak terjadi ketimpangan data.

## Tangkapan Layar

Seluruh pengujian unit pada proyek `p14-transaksi-laporan` lulus tanpa error (`Tests run: 43, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`, melebihi target minimal 39 test lulus), termasuk `EksporCsvTest`, `FormatTest`, dan `ValidatorTest`.

![Hasil Unit Test Lulus](images14/SS_43_Test_Lulus.png)

## Deklarasi Penggunaan AI

- Aplikasi yang digunakan: Google Gemini dan Claude
- Deklarasi Penggunaan: Membantu merapikan kode modul laporan, menafsirkan hasil eksperimen dan pengujian, serta menyusun draf dokumentasi `README.md` (dengan seluruh hasil uji dan refleksi observasi divalidasi manual).
