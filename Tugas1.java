import java.util.Scanner;

public class Tugas1 {
    static Scanner sc = new Scanner(System.in);

    static int rekursif(int n) {
        if (n == 0) {
            return 0;
        }
        System.out.print("Masukkan angka ke-" + n + ": ");
        int angka = sc.nextInt();
        return angka + rekursif(n - 1);
    }

    static int iteratif(int n) {
        int total = 0;
        for (int j = n; j >= 1; j--) {
            System.out.print("Masukkan angka ke-" + j + ": ");
            int angka = sc.nextInt();
            total += angka;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int n = sc.nextInt();

        System.out.println("Rekursif");
        int hasilRek = rekursif(n);
        System.out.println("Total dari " + n + " angka yang dimasukkan adalah: " + hasilRek);

        System.out.println("Iteratif");
        int hasilIter = iteratif(n);
        System.out.println("Total dari " + n + " angka yang dimasukkan adalah: " + hasilIter);
    }
}