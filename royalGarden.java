public class royalGarden {

    static int hargaAglonema = 75000;
    static int hargaKeladi = 50000;
    static int hargaAlocasia = 60000;
    static int hargaMawar = 10000;
    
    static int[][] stock = {
        {10, 5, 15, 7},   
        {6, 11, 9, 12},   
        {2, 10, 10, 5},   
        {5, 7, 12, 9}     
    };
    
    public static int hitungPendapatan(int cabang) {
        int aglonema = stock[cabang][0];
        int keladi = stock[cabang][1];
        int alocasia = stock[cabang][2];
        int mawar = stock[cabang][3];
        
        int pendapatan = (aglonema * hargaAglonema) + 
                        (keladi * hargaKeladi) + 
                        (alocasia * hargaAlocasia) + 
                        (mawar * hargaMawar);
        
        return pendapatan;
    }
    
    public static String tentukanStatus(int pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }
    
    public static void tampilkanPendapatan() {
        System.out.println("================================================================================");
        System.out.println("LAPORAN PENDAPATAN ROYAL GARDEN");
        System.out.println("================================================================================");
        
        String header = String.format("%-20s %20s %25s", "Cabang", "Pendapatan", "Status");
        System.out.println(header);
        System.out.println("================================================================================");
        
        for (int i = 0; i < stock.length; i++) {
            int pendapatan = hitungPendapatan(i);
            String status = tentukanStatus(pendapatan);
            
            String baris = String.format("%-20s Rp %,17d %25s", 
                "RoyalGarden " + (i + 1), pendapatan, status);
            System.out.println(baris);
        }
        
        System.out.println("================================================================================");
    }
    
    public static void main(String[] args) {

        System.out.println("STOCK BUNGA ROYAL GARDEN");
        System.out.println("================================================================================");
        
        String headerStock = String.format("%-20s %10s %10s %10s %10s", 
            "Cabang", "Aglonema", "Keladi", "Alocasia", "Mawar");
        System.out.println(headerStock);
        System.out.println("================================================================================");
        
        for (int i = 0; i < stock.length; i++) {
            String barisStock = String.format("%-20s %10d %10d %10d %10d",
                "RoyalGarden " + (i + 1), 
                stock[i][0], stock[i][1], stock[i][2], stock[i][3]);
            System.out.println(barisStock);
        }
        System.out.println("================================================================================");
        System.out.println();
        
        tampilkanPendapatan();
    }
}