# Pertemuan 11: Akses Database dengan JDBC

Mata Kuliah: Pemrograman Berbasis Objek 2 (TIF1508)

Materi: koneksi JDBC ke MySQL, CRUD dengan PreparedStatement, try-with-resources, bahaya SQL injection, dan konfigurasi koneksi lewat config.properties.

## Jawaban Eksperimen (Praktikum 6)

1. Klik Stop di Laragon, lalu jalankan UjiKoneksi. Pesan apa yang muncul?

Muncul pesan `Koneksi gagal: Communications link failure`. Hal ini terjadi karena MySQL di Laragon sudah dimatikan, sehingga program tidak dapat tersambung ke database. Pesan ini dicetak oleh blok `catch (SQLException e)` di UjiKoneksi, sehingga program tidak mengalami error dan hanya menampilkan pesan gagal.

2. Ganti nama config.properties menjadi config.txt, lalu jalankan UjiKoneksi. Exception apa yang terjadi dan dari method mana?

Yang terjadi adalah `IllegalStateException` dengan pesan "File config.properties tidak ditemukan". Exception ini dilempar dari method `bacaKonfigurasi()` di kelas KoneksiDatabase, karena file config.properties sudah saya ganti namanya menjadi config.txt. Program langsung berhenti karena UjiKoneksi hanya menangkap `SQLException`, sedangkan `IllegalStateException` bukan `SQLException`.

3. Di CrudBukuKonsol, ubah kode PBO-101 menjadi PBO-001. Mengapa INSERT ditolak? Constraint apa yang bekerja?

INSERT ditolak dengan error `Duplicate entry 'PBO-001' for key 'buku.kode'`, karena kode PBO-001 sudah dipakai buku lain (Core Java Fundamentals). Constraint yang bekerja adalah UNIQUE pada kolom `kode` di tabel `buku`.

4. Di method cariJudul, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?

Terjadi `SQLException` dengan pesan `No value specified for parameter 1`. Tanda tanya (?) di query belum diisi nilai, sehingga query tidak dapat dijalankan.

## Latihan Mandiri: CRUD Anggota

Mengapa MySQL menolak penghapusan anggota 2410010001?

Karena anggota dengan NPM 2410010001 (Siti Rahmah) sudah memiliki data di tabel `peminjaman`. Kolom `anggota_id` di tabel tersebut adalah FOREIGN KEY yang mengacu ke `anggota.id`, sehingga anggota itu tidak boleh dihapus selama masih ada data peminjaman yang memakainya.

## Pertanyaan Refleksi

1. Apa perbedaan executeQuery dan executeUpdate?

`executeQuery` dipakai untuk SELECT dan hasilnya berupa `ResultSet`, yaitu data yang dibaca baris demi baris dengan `next()`. Sedangkan `executeUpdate` dipakai untuk INSERT, UPDATE, dan DELETE, dengan hasil berupa angka jumlah baris yang berubah.

2. Mengapa nomor parameter PreparedStatement dimulai dari 1 dan tidak mengikuti urutan kolom tabel?

Karena nomor parameter mengikuti urutan tanda tanya (?) di query, dihitung dari kiri dan dimulai dari 1, bukan urutan kolom di tabel. Contohnya `UPDATE buku SET stok = ? WHERE id = ?`, maka `stok` adalah parameter 1 dan `id` adalah parameter 2.

3. Jelaskan dengan kata-kata sendiri mengapa input `admin' --` dapat membuat login tembus.

Karena input langsung digabung ke teks SQL. Tanda petik di `admin'` menutup teks username lebih awal, lalu `-- ` membuat sisa query menjadi komentar. Pengecekan password ikut menjadi komentar dan tidak dijalankan, sehingga cukup mengetahui username saja untuk bisa login. Jika memakai PreparedStatement, input dianggap data biasa, sehingga login ditolak.

4. Apa akibatnya jika Connection tidak pernah ditutup pada aplikasi yang berjalan lama?

Koneksi akan menumpuk terus sampai mencapai batas MySQL. Setelah itu MySQL menolak koneksi baru dan aplikasi tidak dapat mengakses database lagi.

5. Mengapa kredensial database tidak boleh ditulis di dalam kode?

Karena kode diunggah ke GitHub dan bisa dilihat orang lain, sehingga user dan password database ikut terbuka. Oleh karena itu kredensial disimpan di config.properties yang dimasukkan ke .gitignore, dan yang diunggah hanya config.example.properties sebagai contoh.

## Tangkapan Layar

Keluaran CrudAnggotaKonsol: daftar 6 anggota, tambah anggota uji, cari, ubah email, hapus anggota uji, lalu penghapusan 2410010001 ditolak karena foreign key. Diakhiri BUILD SUCCESS.

![Keluaran CrudAnggotaKonsol](images11/SS_CrudAnggotaKonsol.png)

## 3. Deklarasi Penggunaan AI

- **Aplikasi yang digunakan:** Claude
- **Deklarasi Penggunaan:** Memperjelas isi modul, membantu memahami maksud tugas Latihan Mandiri.
