import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("================================================================================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("================================================================================");
        
        System.out.print("masukkan jumlah mata kuliah: ");
        int jumlahMK = sc.nextInt();
        sc.nextLine();
        
        String[] namaMK = new String[jumlahMK];
        int[] sks = new int[jumlahMK];
        String[] nilaiHuruf = new String[jumlahMK];
        double[] nilaiAngka = new double[jumlahMK];
        double[] bobotNilai = new double[jumlahMK];
    
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nama MK ke-" + (i + 1) + ": ");
            namaMK[i] =sc.nextLine();
            
            System.out.print("SKS: ");
            sks[i] =sc.nextInt();
        sc.nextLine();
        }

        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("masukkan nilai Angka untuk MK " + namaMK[i] + ": ");
            nilaiAngka[i] =sc.nextDouble();
        sc.nextLine();
        }
        
        System.out.println();
        System.out.println("================================================================================");
        System.out.println("hasil Konversi Nilai");
        System.out.println("================================================================================");
    
        int totalSKS = 0;
        for (int i = 0; i < jumlahMK; i++) {
            totalSKS = totalSKS + sks[i];
            
            double nilai = nilaiAngka[i];
            if (nilai >= 80) {
                nilaiHuruf[i] = "A";
                bobotNilai[i] = 4.0;
            } else if (nilai >= 73) {
                nilaiHuruf[i] = "B+";
                bobotNilai[i] = 3.5;
            } else if (nilai >= 65) {
                nilaiHuruf[i] = "B";
                bobotNilai[i] = 3.0;
            } else if (nilai >= 60) {
                nilaiHuruf[i] = "C+";
                bobotNilai[i] = 2.5;
            } else if (nilai >= 50) {
                nilaiHuruf[i] = "C";
                bobotNilai[i] = 2.0;
            } else if (nilai >= 39) {
                nilaiHuruf[i] = "D";
                bobotNilai[i] = 1.0;
            } else {
                nilaiHuruf[i] = "E";
                bobotNilai[i] = 0.0;
            }
        }
        
        System.out.println("MK                                          Nilai Angka  Nilai Huruf  Bobot Nilai");
        System.out.println("================================================================================");
        
        double totalBobotSKS = 0;
        for (int i = 0; i < jumlahMK; i++) {
            totalBobotSKS = totalBobotSKS + (bobotNilai[i] * sks[i]);
            
            String formatBaris = String.format("%-44s %12.2f %12s %12.2f", 
                namaMK[i], nilaiAngka[i], nilaiHuruf[i], bobotNilai[i]);
            System.out.println(formatBaris);
        }
        
        double ipSemester = totalBobotSKS / totalSKS;
        
        System.out.println("================================================================================");
        System.out.println("IP : " + String.format("%.2f", ipSemester));
        
    sc.close();
    }
}
