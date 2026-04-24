package Jawaban2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;
        String lanjut;

        System.out.println("Welcome to ParkingChan");

        do {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenis = scanner.next();
            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String tipeDurasi = scanner.next();

            if (tipeDurasi.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                k.hitungBiaya(durasi);
            } else if (tipeDurasi.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time: ");
                int masuk = scanner.nextInt();
                System.out.print("Enter exit time : ");
                int keluar = scanner.nextInt();
                k.hitungBiaya(masuk, keluar);
            }

            // Print Summary
            System.out.println("---- PARKING SUMMARY ----");
            // Kapitalisasi huruf pertama jenis kendaraan
            String jenisDisplay = k.getJenis().substring(0, 1).toUpperCase() + k.getJenis().substring(1);
            System.out.println("Vehicle Type   : " + jenisDisplay);
            System.out.println("Parking Time   : " + k.getDurasi() + " hour(s)");
            System.out.println("Total Fee      : Rp" + k.getBiaya());

            totalKendaraan++;
            totalSemuaBiaya += k.getBiaya();

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.next();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("==== FINAL REPORT ====");
        System.out.println("Total Vehicle Final      : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : " + totalSemuaBiaya);
        System.out.println("Thank You.....");

        scanner.close();
    }
}