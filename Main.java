import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Menyimpan 5 nama Mahasiswa ke array
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Sucipto", "2440023",
                "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Herdi Santoso", "2440035",
                "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Pujianti", "2440076",
                "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Ridwan", "2440062",
                "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Sutena", "2440042",
                "Akuntansi", 3.20);

        // Menampilkan seluruh data mahasiswa menggunakan loop
        System.out.println("=== Data Mahasiswa ===");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
            System.out.println();
        }

        // Mencari mahasiswa berdasarkan NIM dari input pengguna
        Mahasiswa target = null;
        while (target == null) {
            System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
            String nimDicari = input.nextLine().trim();
            target = cariMahasiswa(daftar, nimDicari);
            if (target == null) {
                System.out.println("NIM " + nimDicari
                        + " tidak ditemukan, silakan coba lagi.");
            }
        }

        // Membaca IPK baru, input diulang jika format atau nilai tidak valid
        boolean berhasil = false;
        while (!berhasil) {
            System.out.print("Masukkan IPK baru: ");
            String teks = input.nextLine().trim().replace(',', '.');
            try {
                double ipkBaru = Double.parseDouble(teks);
                target.updateIpk(ipkBaru);
                berhasil = true;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka, contoh 3.25.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Data berhasil diperbarui!");
        System.out.println();

        // Menampilkan kembali data yang diperbarui dan status kelulusan
        System.out.println("=== Data Mahasiswa ===");
        target.tampilkanInfoDenganStatus();
        System.out.println();

        // menampilkan data, status, dan predikat semua mahasiswa
        System.out.println("=== Data Mahasiswa dan Predikat Akademik ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfoLengkap();
            System.out.println();
        }

        input.close();
    }
    public static Mahasiswa cariMahasiswa(Mahasiswa[] daftar, String nim) {
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nim)) {
                return m;
            }
        }
        return null;
    }
}
