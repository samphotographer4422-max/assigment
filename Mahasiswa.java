import java.util.Locale;

public class Mahasiswa {

    // Atribut private: tidak bisa diakses langsung dari luar class
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    /**
     * Constructor untuk menginisialisasi data mahasiswa saat dibuat.
     * Nilai IPK diisi melalui setter agar validasinya tetap berlaku.
     */
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk);
    }

    // Getter untuk atribut yang hanya perlu dibaca dari luar class
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    // Getter IPK: jalur resmi untuk membaca nilai ipk dari luar class
    public double getIpk() {
        return ipk;
    }

    /**
     * Setter IPK: jalur resmi untuk mengubah nilai ipk dari luar class.
     * IPK di luar rentang 0.00 sampai 4.00 ditolak agar data tetap valid.
     */
    public void setIpk(double ipk) {
        if (ipk < 0.0 || ipk > 4.0) {
            throw new IllegalArgumentException(
                    "IPK harus berada di antara 0.00 dan 4.00.");
        }
        this.ipk = ipk;
    }

    /**
     * Method untuk memperbarui IPK berdasarkan input pengguna.
     * Perubahan tetap melewati setter sehingga validasi tidak terlewati.
     */
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);
    }

    /**
     * Method untuk menentukan status kelulusan.
     * IPK >= 3.00 berarti Lulus, IPK < 3.00 berarti Belum Lulus.
     */
    public String cekKelulusan() {
        if (ipk >= 3.00) {
            return "Lulus";
        }
        return "Belum Lulus";
    }

    /**
     * Method untuk menentukan predikat akademik berdasarkan IPK.
     * Pengecekan dimulai dari batas tertinggi agar rentang tidak tumpang
     * tindih.
     */
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    /**
     * Method untuk menampilkan data dasar mahasiswa (Soal 1).
     * Locale.US dipakai agar IPK selalu tampil dengan titik, contoh 3.75.
     */
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + String.format(Locale.US, "%.2f", ipk));
    }

    // Menampilkan data mahasiswa beserta status kelulusan (Soal 2)
    public void tampilkanInfoDenganStatus() {
        tampilkanInfo();
        System.out.println("Status: " + cekKelulusan());
    }

    // Menampilkan data mahasiswa beserta status dan predikat (Soal 3)
    public void tampilkanInfoLengkap() {
        tampilkanInfoDenganStatus();
        System.out.println("Predikat: " + hitungPredikat());
    }
}
