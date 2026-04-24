package Jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double biaya;

    // Constructor
    public Kendaraan(String jenis) {
        this.jenis = jenis.toLowerCase();
    }

    // Overloading 1: Input manual durasi
    public void hitungBiaya(int durasi) {
        this.durasi = durasi;
        kalkulasiTotal();
    }

    // Overloading 2: Input jam masuk dan keluar
    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
        if (this.durasi < 0) this.durasi += 24; // Handle jika lewat tengah malam
        kalkulasiTotal();
    }

    private void kalkulasiTotal() {
        double tarifPerJam = 0;
        switch (jenis) {
            case "motor": tarifPerJam = 2000; break;
            case "mobil": tarifPerJam = 5000; break;
            case "truk": tarifPerJam = 10000; break;
        }

        biaya = tarifPerJam * durasi;

        // Diskon 10% jika lebih dari 5 jam
        if (durasi > 5) {
            biaya = biaya - (biaya * 0.10);
        }
    }

    public String getJenis() { return jenis; }
    public int getDurasi() { return durasi; }
    public double getBiaya() { return biaya; }
}