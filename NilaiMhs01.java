import java.util.Scanner;
public class NilaiMhs01 {
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) { 
        double nilaiAkhir = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return nilaiAkhir;
    }

    static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String tambah;

        System.out.println("=== REKAP NILAI MAHASISWA ===");
        do {
            System.out.println("Mahasiswa ke-" + (jumlahMahasiswa + 1));
            System.out.print("Nama mahasiswa: ");
            String nama = sc.next();

            double kuis, uts, uas;
            do {
                System.out.print("Nilai Kuis: ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, masukkan ulang!");
                }
            } while (kuis < 0 || kuis > 100);
            do {
                System.out.print("Nilai UTS: ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, masukkan ulang!");
                }
            } while (uts < 0 || uts > 100);
            do {
                System.out.print("Nilai UAS: ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, masukkan ulang!");
                }
            } while (uas < 0 || uas > 100);
            double[] nilaiTugas = new double[5];
            double totalTugas = 0;

            for (int i = 0; i < nilaiTugas.length; i++) {
                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    nilaiTugas[i] = sc.nextDouble();
                    if (nilaiTugas[i] < 0 || nilaiTugas[i] > 100) {
                        System.out.println("Nilai tidak valid, masukkan ulang!");
                    }
                } while (nilaiTugas[i] < 0 || nilaiTugas[i] > 100);
                totalTugas += nilaiTugas[i];
            }
            double rataTugas = totalTugas / 5;
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);
            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama           : " + nama);
            System.out.println("Rata-rata tugas: " + rataTugas);
            System.out.println("Nilai akhir    : " + nilaiAkhir);
            System.out.println("Status         : " + status);
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.next();
        } while (tambah.equalsIgnoreCase("y"));
        System.out.println("\n=== REKAP KESELURUHAN ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMahasiswa);
        System.out.println("Jumlah mahasiswa lulus : " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus : " + jumlahTidakLulus);
        sc.close();
    }
}