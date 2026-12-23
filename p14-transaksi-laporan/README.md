# Pertemuan 12: Integrasi GUI dan Database dengan DAO

Mata Kuliah: Pemrograman Berbasis Objek 2 (TIF1508)

Materi: integrasi GUI Swing dengan database MySQL melalui pola DAO (`BukuDao`, `BukuDaoJdbc`, `BukuDaoMemori`), penanganan exception (`DataAksesException`), dan pemisahan tanggung jawab MVC.

## Jawaban Eksperimen

1. Apa yang terjadi apabila data buku baru ditambahkan, aplikasi ditutup, lalu dijalankan kembali? Bandingkan dengan penyimpanan data di memori (seperti pada Pertemuan 10).

Data buku yang baru ditambahkan tetap tersimpan dan tampil pada tabel setelah aplikasi ditutup maupun dibuka kembali. Hal ini terjadi karena data disimpan secara persisten di database MySQL (`pbo2_perpustakaan`, tabel `buku`), berbeda dengan Pertemuan 10 yang menyimpan data pada `List` di memori sehingga data akan hilang ketika aplikasi ditutup.

2. Apa yang terjadi saat baris `PBO-001` (`Core Java Fundamentals`) dipilih lalu tombol **Hapus** diklik? Jelaskan pesan kesalahan dan alur penanganannya pada kode.

Penghapusan ditolak dan muncul pesan *"Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."* (beserta rincian pelanggaran *foreign key* `fk_peminjaman_buku` pada tabel `peminjaman`) karena data buku masih berelasi. `BukuDaoJdbc.hapus()` menangkap `SQLIntegrityConstraintViolationException`, melempar `DataAksesException`, lalu ditangkap `BukuController.jalankan()` untuk ditampilkan lewat `view.tampilkanKesalahan(...)`.

3. Apa yang terjadi ketika layanan MySQL di Laragon dimatikan lalu tombol **Cari** diklik? Mengapa aplikasi tidak mengalami *crash*?

Aplikasi tidak mengalami *crash* dan menampilkan pesan *"Data buku gagal dibaca."* dengan detail `Communications link failure` karena koneksi ke MySQL gagal dibuka saat layanan dimatikan. `SQLException` dibungkus menjadi `DataAksesException` lalu ditangani oleh `BukuController` dan `view.tampilkanKesalahan(...)`.

4. Apa yang terjadi setelah data `GIT-001` diubah secara langsung melalui HeidiSQL lalu tombol **Cari** diklik pada aplikasi? Jelaskan alasannya.

Judul pada baris `GIT-001` langsung berubah menjadi `Pro Git Edisi 2` saat tombol **Cari** diklik (tanpa otomatis terblok/terpilih) karena `BukuController.muatData()` memanggil DAO untuk menjalankan kueri `SELECT` baru langsung ke MySQL, sehingga data yang tampil selalu mengikuti kondisi terbaru di database.

5. Bagaimana hasil pengujian ketika `AplikasiBuku` diarahkan sementara ke `BukuDaoMemori.denganContoh()` saat MySQL dimatikan? Apa makna arsitektural dari hasil tersebut?

Aplikasi tetap berjalan dan menampilkan data contoh meski MySQL mati karena `BukuDaoMemori.denganContoh()` mengambil data dari `List` di memori tanpa koneksi database. Ini membuktikan `BukuController` dan `PanelBuku` bergantung pada interface `BukuDao`, sehingga implementasi DAO dapat diganti tanpa mengubah controller maupun view.

## Pertanyaan Refleksi

1. Pemisahan Tanggung Jawab (MVC & DAO)

Memisahkan akses database ke dalam interface `BukuDao` dan implementasi `BukuDaoJdbc` membuat `BukuController` serta komponen *view* tidak perlu mengetahui detail SQL maupun koneksi JDBC. Perubahan sumber data cukup dilakukan di lapisan DAO tanpa merombak logika tampilan atau kontroler.

2. Penanganan Kesalahan Database (`DataAksesException`)

Membungkus `SQLException` dan `SQLIntegrityConstraintViolationException` ke dalam `DataAksesException` membantu aplikasi menangani kendala nyata—seperti koneksi terputus atau pelanggaran *foreign key*—secara terstruktur dan informatif melalui dialog kesalahan, alih-alih membiarkan aplikasi berhenti mendadak.

3. Keamanan Konfigurasi & Kebersihan Repository

Pemisahan pengaturan koneksi database agar tidak di-hardcode serta menjaga agar file kredensial/sensitif tidak ikut ter-push ke GitHub menjadi kebiasaan penting saat mengintegrasikan aplikasi desktop dengan database.

## Tangkapan Layar

Aplikasi `SiPerpus: Data Buku (MySQL)` berjalan dengan baik dan berhasil dikompilasi (`BUILD SUCCESS`) pada proyek `p12-dao-jdbc-siperpus`.

![Aplikasi SiPerpus Berjalan](images12/SS_AplikasiSiPerpus_Berjalan.png)

## Deklarasi Penggunaan AI

- **Aplikasi yang digunakan:** Claude
- **Deklarasi Penggunaan:** Membantu untuk memperjelas isi modul yang masih kurang saya pahami.
