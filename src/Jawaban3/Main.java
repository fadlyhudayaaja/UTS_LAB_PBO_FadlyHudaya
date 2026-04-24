package Jawaban3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard game = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        game.displayBoard();

        while (!game.isGameOver()) {
            System.out.print("Masukkan tebakan anda (baris dan kolom) : ");
            int baris = scanner.nextInt();
            int kolom = scanner.nextInt();

            boolean aman = game.guess(baris, kolom);

            if (!aman) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                game.displayBoard();
                break;
            } else {
                if (game.isMenang()) {
                    System.out.println("Selamat anda menang");
                    game.displayBoard();
                    break;
                } else {
                    game.displayBoard();
                }
            }
        }

        scanner.close();
    }
}