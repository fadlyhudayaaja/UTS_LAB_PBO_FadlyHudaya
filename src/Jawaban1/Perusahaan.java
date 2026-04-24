package Jawaban1;
import java.util.ArrayList;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // Menambahkan karyawan dengan validasi ID
    public void tambahKaryawan(Karyawan karyawan) {
        if (cariKaryawan(karyawan.getId()) != null) {
            System.out.println("Gagal: ID Karyawan sudah terdaftar!");
            return;
        }
        if (karyawan.getGaji() < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif!");
            return;
        }
        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    // Menghapus karyawan berdasarkan ID
    public void hapusKaryawan(String id) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            daftarKaryawan.remove(k);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    // Mengubah posisi
    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    // Mengubah gaji dengan validasi
    public void ubahGaji(String id, double gajiBaru) {
        if (gajiBaru < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif!");
            return;
        }
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setGaji(gajiBaru);
            System.out.println("Gaji berhasil diubah.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k.toString());
        }
    }

    private Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }
}