# Pertemuan 13: Exception Handling dan Unit Test

Mata Kuliah: Pemrograman Berbasis Objek 2 (TIF1508)

Materi: penanganan exception terstruktur (`AturanPeminjamanException` sebagai checked exception dan `DataAksesException` sebagai unchecked exception), logging, logika bisnis terpisah dari UI dan SQL (`PeminjamanService`), unit test dengan JUnit 5 menggunakan DAO di memori, serta fitur perpanjangan peminjaman (`perpanjang`).

## Jawaban Eksperimen

1. DENDA_PER_HARI = 1000 jadi 2000
Gagal (26 lulus, 3 gagal): kembaliTerlambatDikenaiDenda (expected: <3000> but was: <6000>) dan hitungDendaSesuaiHariTerlambat pada kasus 1 hari (<1000> vs <2000>) serta 5 hari (<5000> vs <10000>). Artinya test menjaga tarif denda tetap Rp1.000 per hari[cite: 3].

2. Di hitungDenda, ganti Math.max(0, hariTerlambat) * DENDA_PER_HARI jadi hariTerlambat * DENDA_PER_HARI
Gagal (28 lulus, 1 gagal): hitungDendaSesuaiHariTerlambat(int, long)[1] (expected: <0> but was: <-2000>). Artinya pengembalian lebih awal dari jatuh tempo menghasilkan denda minus tanpa Math.max(0, ...)[cite: 2].

3. Di kembalikan, jadikan blok if (peminjaman.sudahKembali()) {...} sebagai komentar
Gagal pada kembalikanDuaKaliDitolak karena AturanPeminjamanException tidak dilempar saat buku yang sudah kembali dikembalikan lagi, sehingga stok berisiko bertambah dua kali.

4. Hapus @BeforeEach di PeminjamanServiceTest
Error/Gagal (21 lulus, 1 gagal, 7 error): 7 test error NullPointerException (bukuDao, buku, atau anggota bernilai null karena siapkanData() tidak dijalankan otomatis sebelum tiap test) dan pinjamDitolakJikaAnggotaTidakAda gagal karena melempar NullPointerException alih-alih AturanPeminjamanException, sedangkan hitungDendaSesuaiHariTerlambat tetap lulus karena tidak memakai field[cite: 1].

## Pertanyaan Refleksi

1. Checked vs Unchecked (AturanPeminjamanException vs DataAksesException)
AturanPeminjamanException dibuat checked karena pelanggaran aturan bisnis adalah kondisi wajar yang harus ditangani pemanggil (misalnya memberi pesan jelas ke pengguna), sedangkan DataAksesException unchecked karena error akses data/database jarang bisa diperbaiki langsung di tiap tempat pemanggilan.

2. Pesan pengguna vs Log programmer
Pesan pengguna harus jelas dan ramah tanpa bahasa teknis agar pengguna tahu maksudnya, sedangkan log membantu programmer melacak alur dan debugging masalah teknis.

3. Kenapa tidak pakai MySQL di unit test service
Pakai DAO di memori supaya test cepat, tidak bergantung koneksi/state database, dan selalu mulai dari data yang bersih.

4. Gagal di eksperimen 2
hitungDendaSesuaiHariTerlambat (kasus -2 hari) gagal karena hasilnya -2000 (harus 0). Artinya tanpa Math.max(0, ...), kembali lebih cepat dari jatuh tempo malah menghasilkan denda minus[cite: 2].

5. Manfaat menulis test lebih dulu
Aturan fitur jadi jelas sejak awal dan test langsung menjadi patokan kebenaran kode perpanjang tanpa mengubah file test[cite: 4, 5].

## Tangkapan Layar

Seluruh pengujian unit (ValidatorTest, PeminjamanServiceTest, dan PerpanjanganTest) berhasil dijalankan dan lulus seluruhnya (33 tests passed, Failures: 0, Errors: 0, BUILD SUCCESS) pada proyek p13-exception-junit[cite: 4, 5].

![Hasil 33 Unit Test Lulus](images13/SS_33_Test_Lulus.png)

## Deklarasi Penggunaan AI

- Aplikasi yang digunakan: Claude
- Deklarasi Penggunaan: Membantu memahami isi modul yang masih kurang saya pahami.
