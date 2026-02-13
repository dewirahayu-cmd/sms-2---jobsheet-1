import java.util.Scanner;

public class jadwalKuliah {

    static Scanner sc = new Scanner(System.in);

    static void inputJadwal(String[][] jadwal) {
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));

            System.out.print("Nama Mata Kuliah : ");
            jadwal[i][0] = sc.nextLine();

            System.out.print("Ruang            : ");
            jadwal[i][1] = sc.nextLine();

            System.out.print("Hari Kuliah      : ");
            jadwal[i][2] = sc.nextLine();

            System.out.print("Jam Kuliah       : ");
            jadwal[i][3] = sc.nextLine();
        }
    }

    static void tampilSemua(String[][] jadwal) {
        System.out.println("\n==============================================================");
        System.out.printf("%-3s %-25s %-15s %-10s %-10s\n",
                "No", "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("==============================================================");

        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("%-3d %-25s %-15s %-10s %-10s\n",
                    (i + 1),
                    jadwal[i][0],
                    jadwal[i][1],
                    jadwal[i][2],
                    jadwal[i][3]);
        }
    }

    static void cariHari(String[][] jadwal) {
        System.out.print("Masukkan hari: ");
        String hari = sc.nextLine();

        boolean ada = false;

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.println(jadwal[i][0] + " | " +
                                   jadwal[i][1] + " | " +
                                   jadwal[i][3]);
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Tidak ada jadwal pada hari tersebut.");
        }
    }
    
    static void cariMK(String[][] jadwal) {
        System.out.print("Masukkan nama mata kuliah: ");
        String mk = sc.nextLine();

        boolean ada = false;

        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0].equalsIgnoreCase(mk)) {
                System.out.println("Mata Kuliah : " + jadwal[i][0]);
                System.out.println("Ruang       : " + jadwal[i][1]);
                System.out.println("Hari        : " + jadwal[i][2]);
                System.out.println("Jam         : " + jadwal[i][3]);
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Mata kuliah tidak ditemukan.");
        }
    }

    public static void main(String[] args) {

        System.out.print("Masukkan jumlah jadwal kuliah: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[][] jadwal = new String[n][4];

        inputJadwal(jadwal);

        int pilih;
        do {
            System.out.println("\nMENU");
            System.out.println("1. Tampilkan Semua Jadwal");
            System.out.println("2. Cari Berdasarkan Hari");
            System.out.println("3. Cari Berdasarkan Mata Kuliah");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
    case 1:
        tampilSemua(jadwal);
        break;

    case 2:
        cariHari(jadwal);
        break;

    case 3:
        cariMK(jadwal);
        break;

    default:
        System.out.println("Pilihan tidak valid");
}
        } while (pilih != 0);
    }
}

