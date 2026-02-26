import java.util.Scanner;

public class PencarianPlatNomor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        char[][] KODE = {
            {'A'}, {'B'}, {'D'}, {'E'}, {'F'}, 
            {'G'}, {'H'}, {'L'}, {'N'}, {'T'}
        };
        
        char[][] KOTA = {
            {'B', 'A', 'N', 'T', 'E', 'N'},           
            {'J', 'A', 'K', 'A', 'R', 'T', 'A'},      
            {'B', 'A', 'N', 'D', 'U', 'N', 'G'},      
            {'C', 'I', 'R', 'E', 'B', 'O', 'N'},      
            {'B', 'O', 'G', 'O', 'R'},                
            {'P', 'E', 'K', 'A', 'L', 'O', 'N', 'G', 'A', 'N'}, 
            {'S', 'E', 'M', 'A', 'R', 'A', 'N', 'G'}, 
            {'S', 'U', 'R', 'A', 'B', 'A', 'Y', 'A'}, 
            {'M', 'A', 'L', 'A', 'N', 'G'},           
            {'T', 'E', 'G', 'A', 'L'}                
        };
        
        System.out.println("PROGRAM PENCARIAN KOTA BERDASARKAN KODE PLAT NOMOR");
        System.out.println("===================================================");
        System.out.println("Daftar Kode Plat:");
        System.out.println("A - BANTEN");
        System.out.println("B - JAKARTA");
        System.out.println("D - BANDUNG");
        System.out.println("E - CIREBON");
        System.out.println("F - BOGOR");
        System.out.println("G - PEKALONGAN");
        System.out.println("H - SEMARANG");
        System.out.println("L - SURABAYA");
        System.out.println("N - MALANG");
        System.out.println("T - TEGAL");
        System.out.println("===================================================");
        
        System.out.print("\nMasukkan kode plat nomor: ");
        char kodePlat = sc.next().toUpperCase().charAt(0);
        
        boolean ditemukan = false;
        int index = -1;
        
        for (int i = 0; i < KODE.length; i++) {
            if (KODE[i][0] == kodePlat) {
                ditemukan = true;
                index = i;
                break;
            }
        }
        
        if (ditemukan) {
            System.out.print("Kota: ");
            for (int j = 0; j < KOTA[index].length; j++) {
                if (KOTA[index][j] != '\0') { 
                    System.out.print(KOTA[index][j]);
                }
            }
            System.out.println();
        } else {
            System.out.println("Kode plat nomor tidak ditemukan!");
        }
        
        sc.close();
    }
}
