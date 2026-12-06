public class Main {
    public static void main(String[] args) {
        int[] sayilar = {45, 12, 88, 3, 67, 21, 9, 54, 30, 17};

        for (int i = 0; i < sayilar.length - 1; i++) {
            for (int j = 0; j < sayilar.length - 1 - i; j++) {
                if (sayilar[j] > sayilar[j + 1]) {
                    int gecici = sayilar[j];
                    sayilar[j] = sayilar[j + 1];
                    sayilar[j + 1] = gecici;
                }
            }
        }

        String sonuc = "";
        for (int i = 0; i < sayilar.length; i++) {
            sonuc = sonuc + sayilar[i] + " ";
        }
        System.out.println(sonuc);
    }
}