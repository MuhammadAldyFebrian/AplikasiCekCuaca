package model;

public class RiwayatCuaca {
    public int id;
    public String kota;
    public double suhu;
    public String kondisi;
    public int kelembapan;
    public double angin;
    public String icon;
    public String tanggal;

    public RiwayatCuaca(int id, String kota, double suhu, String kondisi,
                        int kelembapan, double angin, String icon, String tanggal) {

        this.id = id;
        this.kota = kota;
        this.suhu = suhu;
        this.kondisi = kondisi;
        this.kelembapan = kelembapan;
        this.angin = angin;
        this.icon = icon;
        this.tanggal = tanggal;
    }
}
