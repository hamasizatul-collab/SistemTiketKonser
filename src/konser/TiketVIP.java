package konser;

public class TiketVIP extends Tiket {
    private boolean bonusMerchandise;
    private static final long BIAYA_MERCH = 150000;

    public TiketVIP(String kodeTiket, String namaPembeli, String namaKonser, long hargaDasar, int jumlahBeli, boolean bonusMerchandise) {
        super(kodeTiket, namaPembeli, namaKonser, hargaDasar, jumlahBeli);
        this.bonusMerchandise = bonusMerchandise;
    }

    public boolean isBonusMerchandise() { return bonusMerchandise; }
    public void setBonusMerchandise(boolean bonusMerchandise) { this.bonusMerchandise = bonusMerchandise; }

    @Override
    public String getJenisTiket() {
        return "VIP";
    }

    @Override
    public String getKeteranganTambahan() {
        return bonusMerchandise ? "Bonus Merchandise" : "VIP Tanpa Merch";
    }

    // Polymorphism: VIP kena pajak 10% + biaya merchandise Rp 150.000/tiket jika dipilih
    @Override
    public long hitungTotalBayar() {
        long subtotal = getHargaDasar() * getJumlahBeli();
        long pajak = (long) (subtotal * 0.10);
        long biayaTambahan = bonusMerchandise ? (BIAYA_MERCH * getJumlahBeli()) : 0;
        return subtotal + pajak + biayaTambahan;
    }
}