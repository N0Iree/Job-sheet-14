import java.util.Scanner;

public class Percobaan2 {
    static Scanner input = new Scanner(System.in);

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    public static void main(String[] args) {
        System.out.print("Bilangan yang dihitung: ");
        int bilangan = input.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = input.nextInt();
        System.out.println(hitungPangkat(bilangan, pangkat));
    }
}
