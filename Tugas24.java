import java.util.Scanner;
public class Tugas24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] nilai = new int[10][6];
        int i, j;
        double total, rata;
        i = 0;
        while (i < 10) {
            System.out.println("Input nilai responden ke-" + (i + 1));
            j = 0;
            while (j < 6) {
                int input;
                do {
                    System.out.print("Nilai pertanyaan " + (j + 1) + " (1-5): ");
                    input = sc.nextInt();
                    if (input < 1 || input > 5) {
                        System.out.println("Nilai harus antara 1 sampai 5!");
                    }
                } while (input < 1 || input > 5);
                nilai[i][j] = input;
                j = j + 1;
            }
            i = i + 1;
        }
        System.out.println("\n=== Rata-rata Nilai Setiap Responden ===");
        i = 0;
        while (i < 10) {
            total = 0;
            j = 0;
            while (j < 6) {
                total = total + nilai[i][j];
                j = j + 1;
            }
            rata = total / 6;
            System.out.println("Responden " + (i + 1) + ": " + rata);
            i = i + 1;
        }
        System.out.println("\n=== Rata-rata Nilai Setiap Pertanyaan ===");
        j = 0;
        while (j < 6) {
            total = 0;
            i = 0;
            while (i < 10) {
                total = total + nilai[i][j];
                i = i + 1;
            }
            rata = total / 10;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rata);
            j = j + 1;
        }
        sc.close();
    }
}