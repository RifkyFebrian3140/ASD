public class MataKuliahMain24 {
    public static void main(String[] args) {
        MataKuliah24 mk1 = new MataKuliah24();
        mk1.kodeMk = "RTI252008";
        mk1.nama = "Algoritma dan Struktur Dasar";
        mk1.sks = 2;
        mk1.jumlahJam = 4;

        mk1.tampilkanInformasi();
        mk1.ubahSks(4);
        mk1.tambahJam(6);
        mk1.tampilkanInformasi();

        MataKuliah24 mk2 = new MataKuliah24("RTI252003", "Desain Antarmuka", 2, 4);
        mk2.kurangiJam(2);
        mk2.tampilkanInformasi();
    }
}
