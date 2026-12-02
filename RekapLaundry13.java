import java.util.Scanner;

public class RekapLaundry13 {
    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] hargaPerKg = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(Scanner sc, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + namaLayanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-8s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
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

    static void layananTertinggi(int[][] data) {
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

    static void hitungPendapatan(int[][] data) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalPendapatan = 0;

        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s: %d kg x Rp%d = Rp%d%n",
                    namaLayanan[i], berat, hargaPerKg[i], pendapatan);
        }

        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        System.out.println("Apakah ingin menginput ulang data? (y/n): ");
        String jawab = sc.next();
        if (jawab.equalsIgnoreCase("y")) {
            inputData(sc, data);
        }

        tampilTabel(data);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println(namaLayanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + namaHari[idxSibuk]);

        hitungPendapatan(data);
        sc.close();
    }
}
