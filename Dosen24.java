public class Dosen24 {
    String idDosen;
    String nama;
    boolean statusAktif;
    int tahunBergabung;
    String bidangKeahlian;

    void tampilkanInformasi () {
        System.out.println("ID Dosen :" + idDosen);
        System.out.println("Nama :" + nama);
        System.out.println("Status Aktif :" + statusAktif);
        System.out.println("Tahun Bergabung :" + tahunBergabung);
        System.out.println("Bidang Keahlian :" + bidangKeahlian);
    }
    void setStatusAktif (boolean statusAktif) {
        if (statusAktif == true) {
             System.out.println("Dosen sekarang berstatus Aktif");
        } else {
            System.out.println("Dosen sekarang berstatus Tidak Aktif");
        }
    }
    int hitungMasaKerja(int thnSkrg) {
        return thnSkrg - tahunBergabung;
    }
    void ubahKeahlian(String bidang) {
        bidangKeahlian = bidang;
        System.out.println("Bidang keahlian diubah menjadi: " + bidangKeahlian);
    }
    public Dosen24 () {
    }
    public Dosen24 (String idDsn, String nm, boolean StatusAktif, int thnBergabung, String bidangKeahlian) {
        idDosen = idDsn;
        nama = nm;
        this.statusAktif = StatusAktif;
        tahunBergabung = thnBergabung;
        this.bidangKeahlian = bidangKeahlian;
    }
}