public class Gun {
    public String gunAdi;
    public Ders[] dersler = new Ders[8];

    public Gun(String gunAdi) {
        this.gunAdi = gunAdi;
    }

    public void programiGoster() {
        System.out.println("=== " + gunAdi.toUpperCase() + " ===");
        for (int i = 0; i < dersler.length; i++) {
            System.out.print((i + 1) + ". ");
            if (dersler[i] != null) {
                dersler[i].dersBilgisiYazdir();
            } else {
                System.out.println("Boş");
            }
        }
    }
}