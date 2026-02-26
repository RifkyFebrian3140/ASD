import java.util.Scanner;

public class ManajemenJadwalKuliah {
    
    public static void inputJadwal(String[][] jadwal, Scanner sc) {
        for (int i = 0; i < jadwal.length; i++) {
            System.out.println("\n--- Jadwal ke-" + (i + 1) + " ---");
            
            System.out.print("Nama Mata Kuliah: ");
            jadwal[i][0] = sc.nextLine();
            
            System.out.print("Ruang: ");
            jadwal[i][1] = sc.nextLine();
            
            System.out.print("Hari Kuliah: ");
            jadwal[i][2] = sc.nextLine();
            
            System.out.print("Jam Kuliah: ");
            jadwal[i][3] = sc.nextLine();
        }
    }
    
    public static void tampilkanSemuaJadwal(String[][] jadwal) {
        System.out.println("\n========================================================================================================");
        System.out.println("                                    JADWAL KULIAH MAHASISWA                                            ");
        System.out.println("========================================================================================================");
        System.out.printf("%-5s %-35s %-20s %-15s %-20s\n", 
            "No", "Mata Kuliah", "Ruang", "Hari", "Jam");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        
        for (int i = 0; i < jadwal.length; i++) {
            System.out.printf("%-5d %-35s %-20s %-15s %-20s\n", 
                (i + 1), jadwal[i][0], jadwal[i][1], jadwal[i][2], jadwal[i][3]);
        }
        System.out.println("========================================================================================================");
    }
    
    public static void tampilkanJadwalPerHari(String[][] jadwal, String hari) {
        System.out.println("\n========================================================================================================");
        System.out.println("                           JADWAL KULIAH HARI " + hari.toUpperCase() + "                                ");
        System.out.println("========================================================================================================");
        System.out.printf("%-5s %-35s %-20s %-20s\n", 
            "No", "Mata Kuliah", "Ruang", "Jam");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        
        int counter = 1;
        boolean ada = false;
        
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.printf("%-5d %-35s %-20s %-20s\n", 
                    counter, jadwal[i][0], jadwal[i][1], jadwal[i][3]);
                counter++;
                ada = true;
            }
        }
        
        if (!ada) {
            System.out.println("Tidak ada jadwal kuliah pada hari " + hari);
        }
        
        System.out.println("========================================================================================================");
    }
    
    public static void tampilkanJadwalPerMataKuliah(String[][] jadwal, String mataKuliah) {
        System.out.println("\n========================================================================================================");
        System.out.println("                    JADWAL MATA KULIAH: " + mataKuliah.toUpperCase());
        System.out.println("========================================================================================================");
        
        boolean ditemukan = false;
        
        for (int i = 0; i < jadwal.length; i++) {
            if (jadwal[i][0].equalsIgnoreCase(mataKuliah)) {
                System.out.println("Ruang        : " + jadwal[i][1]);
                System.out.println("Hari         : " + jadwal[i][2]);
                System.out.println("Jam          : " + jadwal[i][3]);
                ditemukan = true;
                break;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Mata kuliah \"" + mataKuliah + "\" tidak ditemukan dalam jadwal!");
        }
        
        System.out.println("========================================================================================================");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("========================================================================================================");
        System.out.println("                            SISTEM MANAJEMEN JADWAL KULIAH MAHASISWA                                 ");
        System.out.println("========================================================================================================");
        
        System.out.print("\nMasukkan jumlah jadwal kuliah: ");
        int n = sc.nextInt();
        sc.nextLine();
        
        String[][] jadwal = new String[n][4];
        
        inputJadwal(jadwal, sc);
        
        int pilihan;
        do {
            System.out.println("\n========================================================================================================");
            System.out.println("                                        MENU UTAMA                                                   ");
            System.out.println("========================================================================================================");
            System.out.println("1. Tampilkan Seluruh Jadwal Kuliah");
            System.out.println("2. Tampilkan Jadwal Berdasarkan Hari");
            System.out.println("3. Tampilkan Jadwal Berdasarkan Mata Kuliah");
            System.out.println("0. Keluar");
            System.out.println("========================================================================================================");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();
            
            switch (pilihan) {
                case 1:
                    tampilkanSemuaJadwal(jadwal);
                    break;
                    
                case 2:

                    System.out.print("\nMasukkan hari (contoh: Senin): ");
                    String hari = sc.nextLine();
                    tampilkanJadwalPerHari(jadwal, hari);
                    break;
                    
                case 3:

                    System.out.print("\nMasukkan nama mata kuliah: ");
                    String mataKuliah = sc.nextLine();
                    tampilkanJadwalPerMataKuliah(jadwal, mataKuliah);
                    break;
                    
                case 0:
                    System.out.println("\nTerima kasih telah menggunakan sistem manajemen jadwal kuliah!");
                    break;
                    
                default:
                    System.out.println("\nPilihan tidak valid!");
            }
            
        } while (pilihan != 0);
        
        sc.close();
    }
}
