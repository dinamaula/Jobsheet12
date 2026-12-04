import java.util.Scanner;

public class NilaiMhs10 {
    static Scanner sc = new Scanner(System.in);

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double NA = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return NA;
    }

    public static String tentukanStatus(double NA) {
        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah;

        do {
            System.out.println("\n===== INPUT NILAI MAHASISWA =====");
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();
            double[] nilai = new double[8];
            String[] jenisNilai = {
                "Kuis", "UTS", "UAS", "Tugas 1", "Tugas 2", "Tugas 3", "Tugas 4", "Tugas 5"
            };

            for (int i = 0; i < nilai.length; i++) {

                do { 
                    System.out.print("Masukkan nilai " + jenisNilai[i] + ": ");
                    nilai[i] = sc.nextDouble();

                    if (nilai[i] < 0 || nilai[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }

                } while (nilai[i] < 0 || nilai[i] > 100);
            }

            double totalTugas = 0;

            for (int i = 3; i < 8; i++) {
                totalTugas += nilai[i];
            }
            double rataTugas = totalTugas / 5;
            double NA = hitungNilaiAkhir(nilai[0], nilai[1], nilai[2], rataTugas);
            String status = tentukanStatus(NA);
            jumlahMhs++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.println("\n===== HASIL NILAI MAHASISWA =====");
            System.out.println("Nama Mahasiswa: " + nama);
            System.out.printf("Rata-rata Tugas: %.2f\n", rataTugas);
            System.out.printf("Nilai Akhir: %.2f\n", NA);
            System.out.println("Status: " + status);

            sc.nextLine();

            do { 
                System.out.print("\nTambah mahasiswa? (y/t): ");
                tambah = sc.nextLine();

                if (!tambah.equalsIgnoreCase("y")
                        && !tambah.equalsIgnoreCase("t")) {
                    System.out.println("Masukkan y atau t!");
                }

            } while (!tambah.equalsIgnoreCase("y") && !tambah.equalsIgnoreCase("t"));

        } while (tambah.equalsIgnoreCase("y"));
        
        System.out.println("\n===== REKAP AKHIR KELAS =====");
        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahTidakLulus);

        sc.close(); 
    }
}