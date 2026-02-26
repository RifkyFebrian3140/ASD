public class RoyalGarden {
    
    public static int hitungPendapatan(int aglonema, int keladi, int alocasia, int mawar) {
        final int HARGA_AGLONEMA = 75000;
        final int HARGA_KELADI = 50000;
        final int HARGA_ALOCASIA = 60000;
        final int HARGA_MAWAR = 10000;
        
        int pendapatan = (aglonema * HARGA_AGLONEMA) + 
                        (keladi * HARGA_KELADI) + 
                        (alocasia * HARGA_ALOCASIA) + 
                        (mawar * HARGA_MAWAR);
        
        return pendapatan;
    }
    
    public static String tentukanStatus(int pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }
    
    public static void main(String[] args) {

        int[][] stockBunga = {
            {10, 5, 15, 7},   
            {6, 11, 9, 12},   
            {2, 10, 10, 5},   
            {5, 7, 12, 9}     
        };
        
        System.out.println("LAPORAN PENDAPATAN ROYAL GARDEN");
        System.out.println("==================================================");
        System.out.printf("%-15s %15s %20s\n", "Cabang", "Pendapatan", "Status");
        System.out.println("==================================================");
        
        for (int i = 0; i < stockBunga.length; i++) {
            int aglonema = stockBunga[i][0];
            int keladi = stockBunga[i][1];
            int alocasia = stockBunga[i][2];
            int mawar = stockBunga[i][3];
            
            int pendapatan = hitungPendapatan(aglonema, keladi, alocasia, mawar);
            
            String status = tentukanStatus(pendapatan);
            
            System.out.printf("%-15s Rp%,13d %20s\n", 
                "RoyalGarden " + (i + 1), pendapatan, status);
        }
        
        System.out.println("==================================================");
        
        System.out.println("\nDETAIL STOCK DAN PENDAPATAN PER CABANG:");
        System.out.println("==================================================");
        
        for (int i = 0; i < stockBunga.length; i++) {
            System.out.println("\nRoyalGarden " + (i + 1) + ":");
            System.out.println("  - Aglonema  : " + stockBunga[i][0] + " pot x Rp75.000 = Rp" + 
                String.format("%,d", stockBunga[i][0] * 75000));
            System.out.println("  - Keladi    : " + stockBunga[i][1] + " pot x Rp50.000 = Rp" + 
                String.format("%,d", stockBunga[i][1] * 50000));
            System.out.println("  - Alocasia  : " + stockBunga[i][2] + " pot x Rp60.000 = Rp" + 
                String.format("%,d", stockBunga[i][2] * 60000));
            System.out.println("  - Mawar     : " + stockBunga[i][3] + " pot x Rp10.000 = Rp" + 
                String.format("%,d", stockBunga[i][3] * 10000));
            
            int total = hitungPendapatan(stockBunga[i][0], stockBunga[i][1], 
                                        stockBunga[i][2], stockBunga[i][3]);
            System.out.println("  Total Pendapatan: Rp" + String.format("%,d", total));
            System.out.println("  Status: " + tentukanStatus(total));
        }
    }
}
