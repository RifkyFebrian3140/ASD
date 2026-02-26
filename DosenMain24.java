public class DosenMain24 {
    public static void main(String[] args) {
    Dosen24 dosen1 = new Dosen24 () ;
    dosen1.idDosen        = "D010";
    dosen1.nama           = "Dr. Andi Pratama";
    dosen1.statusAktif    = true;
    dosen1.tahunBergabung = 2012;
    dosen1.bidangKeahlian = "Rekayasa Perangkat Lunak";

    dosen1.tampilkanInformasi();
    dosen1.setStatusAktif(false);
    dosen1.hitungMasaKerja(2026);
    dosen1.ubahKeahlian("Pengembangan Aplikasi Mobile");
    dosen1.tampilkanInformasi();

    Dosen24 dosen2 = new Dosen24("D011", "Dr. Maya Lestari", true, 2018, "Sistem Informasi");
        dosen2.tampilkanInformasi();
    }
}