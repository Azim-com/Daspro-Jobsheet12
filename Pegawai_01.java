import java.util.Scanner;
public class Pegawai_01 {
    static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }
        return terbesar;
    }

    static String tentukanStatusLembur(int totalJam) {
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
        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];
        String[] hari = {"Hari 1", "Hari 2", "Hari 3", "Hari 4", "Hari 5"};

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("Pegawai ke-" + (i + 1));
            System.out.print("Nama pegawai: ");
            nama[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja " + hari[j] + ": ");
                    jamKerja[i][j] = sc.nextInt();

                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                totalPerHari[j] += jamKerja[i][j];
            }
        }
        System.out.println("\n=== REKAP JAM KERJA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("Nama pegawai : " + nama[i]);
            System.out.println("Total jam    : " + totalJam);
            System.out.println("Jam terbanyak: " + jamTerbanyak);
            System.out.println("Status       : " + status);
        }
        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println(hari[j] + " : " + totalPerHari[j] + " jam");

            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: " + hari[hariTertinggi]);
        System.out.println("Total jam: " + totalPerHari[hariTertinggi] + " jam");
        sc.close();
    }
}