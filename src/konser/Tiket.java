package konser;

public abstract class Tiket implements TransaksiInterface {
    // Konsep Encapsulation: atribut dibuat private
    private String kodeTiket;
    private String namaPembeli;
    private String namaKonser;
    private long hargaDasar;
    private int jumlahBeli;

    public Tiket(String kodeTiket, String namaPembeli, String namaKonser, long hargaDasar, int jumlahBeli) {
        this.kodeTiket = kodeTiket;
        this.namaPembeli = namaPembeli;
        this.namaKonser = namaKonser;
        this.hargaDasar = hargaDasar;
        this.jumlahBeli = jumlahBeli;
    }

    // Getter & Setter
    public String getKodeTiket() { return kodeTiket; }
    public void setKodeTiket(String kodeTiket) { this.kodeTiket = kodeTiket; }

    public String getNamaPembeli() { return namaPembeli; }
    public void setNamaPembeli(String namaPembeli) { this.namaPembeli = namaPembeli; }

    public String getNamaKonser() { return namaKonser; }
    public void setNamaKonser(String namaKonser) { this.namaKonser = namaKonser; }

    public long getHargaDasar() { return hargaDasar; }
    public void setHargaDasar(long hargaDasar) { this.hargaDasar = hargaDasar; }

    public int getJumlahBeli() { return jumlahBeli; }
    public void setJumlahBeli(int jumlahBeli) { this.jumlahBeli = jumlahBeli; }

    // Method abstract untuk di-override oleh subclass (Polymorphism)
    public abstract String getJenisTiket();
}