import java.util.Scanner;

public class pemilihan {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("Program Menghitung Nilai Akhir");
        System.out.println("==============================");

        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = sc.nextDouble();

        System.out.print("Masukkan nilai Kuis: ");
        double kuis = sc.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = sc.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = sc.nextDouble();


        if (tugas < 0 || tugas > 100|| kuis < 0 || kuis > 100 
            || uts < 0 || uts > 100 || uas < 0 || uas > 100 ) {
            
            System.out.println("==============================");
            System.out.println("==============================");
            System.out.println("Nilai tidak valid");
            System.out.println("==============================");
            System.out.println("==============================");
            
        } else { 
            double nilaiAkhir = (0.20 * tugas) + (0.20 * kuis) + (0.30 * uts) + (0.30 * uas);
            String nilaiHuruf;
            String status;

                if (nilaiAkhir >= 80 && nilaiAkhir <= 100) {
                nilaiHuruf = "A";
                status = "SELAMAT ANDA LULUS";
            } else if (nilaiAkhir >= 73 && nilaiAkhir < 80) {
                nilaiHuruf = "B+";
                status = "SELAMAT ANDA LULUS";
            } else if (nilaiAkhir >= 65 && nilaiAkhir < 73) {
                nilaiHuruf = "B";
                status = "SELAMAT ANDA LULUS";
            } else if (nilaiAkhir >= 60 && nilaiAkhir < 65) {
                nilaiHuruf = "C+";
                status = "SELAMAT ANDA LULUS";
            } else if (nilaiAkhir >= 50 && nilaiAkhir < 60) {
                nilaiHuruf = "C";
                status = "SELAMAT ANDA LULUS";
            } else if (nilaiAkhir >= 39 && nilaiAkhir < 50) {
                nilaiHuruf = "D";
                status = "MAAF ANDA TIDAK LULUS";
            } else {
                nilaiHuruf = "E";
                status = "MAAF ANDA TIDAK LULUS";
            }
            
            System.out.println("nilai akhir : " + nilaiAkhir);
            System.out.println("Nilai Huruf :" + nilaiHuruf);
            System.out.println("====================");
            System.out.println(status);
        }
        
        sc.close();
        }
        }
