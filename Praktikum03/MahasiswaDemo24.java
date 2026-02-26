package Praktikum03;
import java.util.Scanner;

public class MahasiswaDemo24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Mahasiswa24[] arrayOfMahasiswa = new Mahasiswa24[3];
        String dummy;

        for (int i=0; i < 3; i++) {
            arrayOfMahasiswa[i] = new Mahasiswa24 ();

            System.out.println("Masukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("NIM   : ");
            arrayOfMahasiswa[i].nim = sc.nextLine();
            System.out.print("Nama   : ");
            arrayOfMahasiswa[i].nama = sc.nextLine();
            System.out.print("Kelas   : ");
            arrayOfMahasiswa[i].kelas = sc.nextLine();
            System.out.print("IPK   : ");
            dummy = sc.nextLine();
            arrayOfMahasiswa[i].ipk = Float.parseFloat(dummy);
            System.out.println("----------------------------");
        }

        for (int i=0; i < 3; i++) {
            System.out.println("Data Mahasiswa ke-" + (i +1));
            System.out.println("NIM\t\t\t: " + arrayOfMahasiswa[i].nim);
            System.out.println("Nama\t: " + arrayOfMahasiswa[i].nama);
            System.out.println("Kelas\t: " + arrayOfMahasiswa[i].kelas);
            System.out.println("IPK\t\t: " + arrayOfMahasiswa[i].ipk);
            System.out.println("--------------------------------");

            sc.close();
        }
    }
}
