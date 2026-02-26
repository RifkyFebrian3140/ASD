import java.util.Scanner;

public class ProgramIPSemester {
    
    public static double konversiNilai(String nilaiHuruf) {
        switch (nilaiHuruf.toUpperCase()) {
            case "A":
                return 4.0;
            case "B+":
                return 3.5;
            case "B":
                return 3.0;
            case "C+":
                return 2.5;
            case "C":
                return 2.0;
            case "D":
                return 1.0;
            case "E":
                return 0.0;
            default:
                return 0.0;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Program Menghitung IP Semester");
        System.out.println("================================");
        
        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMK = sc.nextInt();
        sc.nextLine();
        
        String[] namaMK = new String[jumlahMK];
        int[] sks = new int[jumlahMK];
        String[] nilaiHuruf = new String[jumlahMK];
        double[] nilaiSetara = new double[jumlahMK];
        double[] bobotNilai = new double[jumlahMK];
        
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("masukkan nilai Angka untuk MK " + (i + 1) + ": ");
            double nilaiAngka = sc.nextDouble();
            sc.nextLine();
            
            if (nilaiAngka >= 80 && nilaiAngka <= 100) {
                nilaiHuruf[i] = "A";
            } else if (nilaiAngka >= 73 && nilaiAngka < 80) {
                nilaiHuruf[i] = "B+";
            } else if (nilaiAngka >= 65 && nilaiAngka < 73) {
                nilaiHuruf[i] = "B";
            } else if (nilaiAngka >= 60 && nilaiAngka < 65) {
                nilaiHuruf[i] = "C+";
            } else if (nilaiAngka >= 50 && nilaiAngka < 60) {
                nilaiHuruf[i] = "C";
            } else if (nilaiAngka >= 39 && nilaiAngka < 50) {
                nilaiHuruf[i] = "D";
            } else {
                nilaiHuruf[i] = "E";
            }
            
            nilaiSetara[i] = konversiNilai(nilaiHuruf[i]);
        }
        
        System.out.println("\nhasil Konversi Nilai");
        System.out.println("================================");
        
        int totalSKS = 0;
        double totalBobotNilai = 0;
        
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Masukkan nama MK ke-" + (i + 1) + ": ");
            namaMK[i] = sc.nextLine();
            
            System.out.print("Masukkan SKS MK " + namaMK[i] + ": ");
            sks[i] = sc.nextInt();
            sc.nextLine();
            
            bobotNilai[i] = nilaiSetara[i] * sks[i];
            totalSKS += sks[i];
            totalBobotNilai += bobotNilai[i];
        }
        
        System.out.println("\n================================");
        System.out.printf("%-40s %12s %12s %12s\n", "MK", "Nilai Angka", "Nilai Huruf", "Bobot Nilai");
        
        for (int i = 0; i < jumlahMK; i++) {
            double nilaiAngka = 0;
            switch (nilaiHuruf[i]) {
                case "A": nilaiAngka = 85.00; break;
                case "B+": nilaiAngka = 75.00; break;
                case "B": nilaiAngka = 70.00; break;
                case "C+": nilaiAngka = 62.00; break;
                case "C": nilaiAngka = 55.00; break;
                case "D": nilaiAngka = 45.00; break;
                case "E": nilaiAngka = 30.00; break;
            }
            
            System.out.printf("%-40s %12.2f %12s %12.2f\n", 
                namaMK[i], nilaiAngka, nilaiHuruf[i], bobotNilai[i]);
        }

        double ipSemester = totalBobotNilai / totalSKS;
        System.out.println("\nIP : " + String.format("%.2f", ipSemester));
        
        sc.close();
    }
}
