package model;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || bolum == null) {
            throw new IllegalArgumentException("Hasta ve bölüm boş olamaz.");
        }
        if (saat == null || saat.length() != 5 || saat.charAt(2) != ':') {
            throw new IllegalArgumentException("Saat 09:30 biçiminde olmalıdır.");
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (this.durum.kapandiMi()) {
            throw new IllegalStateException("Kapanmış randevunun durumu değiştirilemez.");
        }
        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return saat + " | " + bolum + " | " + hasta + " | " + durum;
    }
}
