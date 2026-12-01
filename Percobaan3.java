import java.util.Scanner;
public class Percobaan3 {
    static Scanner input = new Scanner(System.in);

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }
    public static void main(String[] args) {
        System.out.print("Jumlah saldo awal : ");
        double saldoAwal = input.nextInt();
        System.out.print("Lamanya investasi (tahun) : ");
        int tahun = input.nextInt();
        System.out.println("Jumlah saldo setelah " + tahun + " tahun : "
                + hitungLaba(saldoAwal, tahun));
    }
}