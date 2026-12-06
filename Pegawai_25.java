import java.util.Scanner;

public class Pegawai_25 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int terbanyak = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > terbanyak) {
                terbanyak = jamPegawai[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n--- Data Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama pegawai: ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja Hari " + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Jam Kerja Per Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " -> Total: " + totalJam
                    + " jam | Terbanyak: " + jamTerbanyak
                    + " jam | Status: " + status);
        }

        System.out.println("\n=== Rekap Total Jam Kerja Per Hari ===");
        int hariTertinggi = 1;
        int totalTertinggi = -1;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari + " jam");

            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari "
                + hariTertinggi + " (" + totalTertinggi + " jam)");

        sc.close();
    }
}