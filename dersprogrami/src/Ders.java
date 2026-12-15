public class Ders {
    public String dersAdi;
    public String ogretmen;
    public double ortalama;

    public Ders(String dersAdi, String ogretmen, double ortalama) {
        this.dersAdi = dersAdi;
        this.ogretmen = ogretmen;
        this.ortalama = ortalama;
    }

    public void dersBilgisiYazdir() {
        System.out.println(dersAdi + " | Öğretmen: " + ogretmen + " | Ortalama: " + ortalama);
    }
}