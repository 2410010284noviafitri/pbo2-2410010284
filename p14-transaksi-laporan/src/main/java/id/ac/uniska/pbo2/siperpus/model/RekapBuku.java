package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris rekap peminjaman per buku. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}