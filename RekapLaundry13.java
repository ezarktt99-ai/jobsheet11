import java.util.Scanner;

public class RekapLaundry13 {
    static void inputLayanan(Scanner sc, String[] namaLayanan, int[] hargaPerKg) {
        for (int i = 0; i < namaLayanan.length; i++) {
            sc.nextLine();
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Masukkan harga per kg untuk " + namaLayanan[i] + ": ");
            hargaPerKg[i] = sc.nextInt();
        }
    }

    static void inputData(Scanner sc, String[] namaLayanan, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + namaLayanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(String[] namaLayanan, int[] hargaPerKg, int[][] data) {
        int jumlahHari = data[0].length;
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-18s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-10s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%-8d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(String[] namaLayanan, int[][] data) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int currentTotal = totalPerLayanan(data, i);
            if (currentTotal > maxTotal) {
                maxTotal = currentTotal;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi: " + namaLayanan[idxMax] +
                " (" + maxTotal + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }

        return idxHariMax;
    }

    static void hitungPendapatan(String[] namaLayanan, int[] hargaPerKg, int[][] data) {
        int jumlahHari = data[0].length;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalPendapatan = 0;

        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-18s: %d kg x Rp%d = Rp%d%n",
                    namaLayanan[i], berat, hargaPerKg[i], pendapatan);
        }

        System.out.println("Total pendapatan selama " + jumlahHari + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();

        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(sc, namaLayanan, hargaPerKg);
        inputData(sc, namaLayanan, data);
        tampilTabel(namaLayanan, hargaPerKg, data);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(namaLayanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(namaLayanan, data);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        hitungPendapatan(namaLayanan, hargaPerKg, data);
        sc.close();
    }
}