import java.util.Scanner;

public class BankSampah13 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double beratSetoran, double hargaPerKg) {
        return beratSetoran * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }

    public static void main(String[] args) {
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        System.out.println("\n=== SALDO SETIAP NASABAH ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: Rp %.0f%n", (i + 1), saldo);
        }

        int idxMax = nasabahTerbanyak(dataSetoran);
        System.out.println("\nSetoran terbesar dimiliki oleh Nasabah ke-" + (idxMax + 1) +
                " dengan berat " + dataSetoran[idxMax] + " kg.");

        sc.close();
    }
}
