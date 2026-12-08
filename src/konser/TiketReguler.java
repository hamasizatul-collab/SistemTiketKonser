package konser;

public class TiketReguler extends Tiket {
    private String zonaKursi;

    public TiketReguler(String kodeTiket, String namaPembeli, String namaKonser, long hargaDasar, int jumlahBeli, String zonaKursi) {
        super(kodeTiket, namaPembeli, namaKonser, hargaDasar, jumlahBeli);
        this.zonaKursi = zonaKursi;
    }

    public String getZonaKursi() { return zonaKursi; }
    public void setZonaKursi(String zonaKursi) { this.zonaKursi = zonaKursi; }

    @Override
    public String getJenisTiket() {
        return "Reguler";
    }

    @Override
    public String getKeteranganTambahan() {
        return "Zona " + zonaKursi;
    }

    // Polymorphism: Reguler kena pajak hiburan 10%
    @Override
    public long hitungTotalBayar() {
        long subtotal = getHargaDasar() * getJumlahBeli();
        long pajak = (long) (subtotal * 0.10);
        return subtotal + pajak;
    }
}