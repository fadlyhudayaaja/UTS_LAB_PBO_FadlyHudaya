package Jawaban3;
import java.util.Random;

public class LotreBoard {
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;
    private int kotakAmanTerbuka = 0;
    private boolean kenaBom = false;

    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
        generateBoard();
    }

    public void generateBoard() {
        // Inisialisasi awal
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0; // 0 = aman
            }
        }

        // Taruh 2 bom (1 = bom) secara acak
        Random rand = new Random();
        int bomDitempatkan = 0;
        while (bomDitempatkan < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bomDitempatkan++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        // Validasi input di luar batas
        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Koordinat di luar batas!");
            return true;
        }

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            board[row][col] = 'X'; // X untuk bom
            kenaBom = true;
            return false;
        } else {
            board[row][col] = '0'; // 0 untuk aman
            kotakAmanTerbuka++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isGameOver() {
        return kenaBom || kotakAmanTerbuka == 18;
    }

    public boolean isMenang() {
        return kotakAmanTerbuka == 18;
    }
}