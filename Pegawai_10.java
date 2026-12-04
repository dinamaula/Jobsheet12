import java.util.Scanner;

public class Pegawai_10 {
    static Scanner input = new Scanner(System.in);

    static int cariJamTerbanyak(int[] jam) {
        int terbesar = jam[0];

        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > terbesar) {
                terbesar = jam[i];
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
        int jumlahPegawai;

        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = input.nextInt();

        while (jumlahPegawai <= 0) {
            System.out.println("Jumlah pegawai harus lebih dari 0!");
            System.out.print("Masukkan jumlah pegawai: ");
            jumlahPegawai = input.nextInt();
        }
        
        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Masukkan nama: ");
            nama[i] = input.next();

            for (int j = 0; j < 5; j++) {
                
                do { 
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jamKerja[i][j] = input.nextInt();

                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }

                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);

                totalPerHari[j] += jamKerja[i][j];
            }
        }

        System.out.println("\n===== REKAP JAM KERJA PEGAWAI =====");

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama Pegawai: " + nama[i]);
            System.out.println("Total Jam: " + totalJam);
            System.out.println("Jam Terbanyak: " + jamTerbanyak);
            System.out.println("Status: " + status);
        }
        
        System.out.println("\n===== TOTAL JAM KERJA PER HARI =====");
        int hariTerbesar = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Hari ke-" + (i + 1) + " : " + totalPerHari[i]);

            if (totalPerHari[i] > totalPerHari[hariTerbesar]) {
                hariTerbesar = i;
            }
        }

        System.out.println("\nHari dengan total jam kerja tertinggi: Hari ke-" + (hariTerbesar + 1));
        System.out.println("Total jam: " + totalPerHari[hariTerbesar]);

        input.close();
    }
}