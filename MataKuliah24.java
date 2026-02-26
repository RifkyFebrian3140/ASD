public class MataKuliah24 {
    String kodeMk;
    String nama;
    int sks;
    int jumlahJam;

    void tampilkanInformasi () {
        System.out.println("Kode Mata Kuliah: " + kodeMk);
        System.out.println("Nama : " + nama);
        System.out.println("SKS: " + sks);
        System.out.println("Jumlah Jam: " + jumlahJam);
    }
    void ubahSks (int sksBaru) {
        sks = sksBaru;
        System.out.println("SKS Mata Kuliah berhasil di ubah menjadi "+ sksBaru +" SKS");
    } 
    void tambahJam (int jam) {
        jumlahJam = jam;
    }
    void kurangiJam (int jam) {
        if (jam <= jumlahJam) {
            jumlahJam -= jam;
            System.out.println("Pengurangan berhasil. Jumlah jam sekarang " + jumlahJam + " jam.");
        } else {
            System.out.println("Pengurangan gagal. Jumlah jam tidak mencukupi");
        }
    }
    public MataKuliah24 () {
    }
    public MataKuliah24 (String kdMk, String nm, int sks, int jumJam) {
        kodeMk = kdMk;
        nama = nm;
        this.sks = sks;
        jumlahJam = jumJam;
    }
}
