import java.util.Scanner;

public class kodePlatNomor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] kode = {'A','B','D','E','F','G','H','L','N','T'};

        char[][] kota = {
            {'B','A','N','T','E','N'},
            {'J','A','K','A','R','T','A'},
            {'B','A','N','D','U','N','G'},
            {'C','I','R','E','B','O','N'},
            {'B','O','G','O','R'},
            {'P','E','K','A','L','O','N','G','A','N'},
            {'S','E','M','A','R','A','N','G'},
            {'S','U','R','A','B','A','Y','A'},
            {'M','A','L','A','N','G'},
            {'T','E','G','A','L'}
        };

        System.out.println("===============================================");
        System.out.println("PROGRAM PENCARIAN KOTA BERDASARKAN KODE PLAT");
        System.out.println("===============================================");

        System.out.print("Masukkan kode plat nomor: ");
        String kodesc = sc.next();

        boolean ditemukan = false;

        for (int i = 0; i < kode.length; i++) {

            if (String.valueOf(kode[i]).equalsIgnoreCase(kodesc)) {

                System.out.print("kota: ");

                for (int j = 0; j < kota[i].length; j++) {
                    if (kota[i][j] != ' ') {
                        System.out.print(kota[i][j]);
                    }
                }

                System.out.println();
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Kode plat tidak ditemukan!");
        }

        sc.close();
    }
}