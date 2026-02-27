package Praktikum03;

import java.util.Scanner;

public class MataKuliahDemo24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah data mata kuliah: ");
        int jumlahElement = Integer.parseInt(sc.nextLine());
        
        MataKuliah24[] arrayOfMataKuliah24 = new MataKuliah24[jumlahElement];

        for (int i = 0; i < jumlahElement; i++) {
            System.out.println("Masukkan Data Matakuliah ke-" + (i + 1));
            arrayOfMataKuliah24[i] = new MataKuliah24();
            arrayOfMataKuliah24[i].tambahData(sc);       
        }

        System.out.println("\n--- Hasil Input Data Mata Kuliah ---");
        for (int i = 0; i < jumlahElement; i++) {
            System.out.println("Data Matakuliah ke-" + (i + 1));
            arrayOfMataKuliah24[i].cetakInfo();         
        }

        sc.close();
    }
}