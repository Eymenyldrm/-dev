public static void main(String[] args) {
    Gun pazartesi = new Gun("Pazartesi");
    pazartesi.dersler[0] = new Ders("Matematik", "Sezen Aksu", 82.5);
    pazartesi.dersler[1] = new Ders("Matematik", "Sezen Aksu", 82.5);
    pazartesi.dersler[2] = new Ders("Türk Dili ve Edebiyatı", "Ahmet Kaya", 88.5);
    pazartesi.dersler[3] = new Ders("Türk Dili ve Edebiyatı", "Ahmet Kaya", 88.5);
    pazartesi.dersler[4] = new Ders("Fizik", "Mustafa Sandal", 74.0);
    pazartesi.dersler[5] = new Ders("Fizik", "Mustafa Sandal", 74.0);
    pazartesi.dersler[6] = new Ders("İngilizce", "Hadise", 85.0);
    pazartesi.dersler[7] = new Ders("Beden Eğitimi", "Sagopa Kajmer", 96.0);

    Gun sali = new Gun("Salı");
    sali.dersler[0] = new Ders("Tarih", "Barış Manço", 91.0);
    sali.dersler[1] = new Ders("Tarih", "Barış Manço", 91.0);
    sali.dersler[2] = new Ders("Kimya", "İbrahim Tatlıses", 68.5);
    sali.dersler[3] = new Ders("Kimya", "İbrahim Tatlıses", 68.5);
    sali.dersler[4] = new Ders("Matematik", "Sezen Aksu", 82.5);
    sali.dersler[5] = new Ders("İngilizce", "Hadise", 85.0);
    sali.dersler[6] = new Ders("Bilişim Teknolojileri", "Cem Karaca", 95.5);
    sali.dersler[7] = new Ders("Bilişim Teknolojileri", "Cem Karaca", 95.5);

    Gun carsamba = new Gun("Çarşamba");
    carsamba.dersler[0] = new Ders("Biyoloji", "Ferdi Tayfur", 79.0);
    carsamba.dersler[1] = new Ders("Biyoloji", "Ferdi Tayfur", 79.0);
    carsamba.dersler[2] = new Ders("Coğrafya", "Ceza", 77.5);
    carsamba.dersler[3] = new Ders("Coğrafya", "Ceza", 77.5);
    carsamba.dersler[4] = new Ders("Türk Dili ve Edebiyatı", "Ahmet Kaya", 88.5);
    carsamba.dersler[5] = new Ders("Matematik", "Sezen Aksu", 82.5);
    carsamba.dersler[6] = new Ders("Görsel Sanatlar", "Norm Ender", 90.0);
    carsamba.dersler[7] = new Ders("Görsel Sanatlar", "Norm Ender", 90.0);

    Gun persembe = new Gun("Perşembe");
    persembe.dersler[0] = new Ders("Fizik", "Mustafa Sandalr", 74.0);
    persembe.dersler[1] = new Ders("Kimya", "İbrahim Tatlıses", 68.5);
    persembe.dersler[2] = new Ders("Matematik", "Sezen Aksu", 82.5);
    persembe.dersler[3] = new Ders("Matematik", "Sezen Aksu", 82.5);
    persembe.dersler[4] = new Ders("İngilizce", "Hadise", 85.0);
    persembe.dersler[5] = new Ders("İngilizce", "Hadise", 85.0);
    persembe.dersler[6] = new Ders("Tarih", "Barış Manço", 91.0);
    persembe.dersler[7] = new Ders("Müzik", "Mabel Matiz", 87.0);

    Gun cuma = new Gun("Cuma");
    cuma.dersler[0] = new Ders("Bilişim Teknolojileri", "Cem Karaca", 95.5);
    cuma.dersler[1] = new Ders("Türk Dili ve Edebiyatı", "Ahmet Kaya", 88.5);
    cuma.dersler[2] = new Ders("Türk Dili ve Edebiyatı", "Ahmet Kaya", 88.5);
    cuma.dersler[3] = new Ders("Biyoloji", "Ferdi Tayfur", 79.0);
    cuma.dersler[4] = new Ders("Coğrafya", "Ceza", 77.5);
    cuma.dersler[5] = new Ders("Din Kültürü ve Ahlak Bilgisi", "Mustafa Ceceli", 92.0);
    cuma.dersler[6] = new Ders("Rehberlik", "Mor ve Ötesi", 100.0);
    cuma.dersler[7] = new Ders("Beden Eğitimi", "Sagopa Kajmer", 96.0);

    Gun[] haftalikProgram = { pazartesi, sali, carsamba, persembe, cuma };

    for (Gun gun : haftalikProgram) {
        gun.programiGoster();
        System.out.println();
    }
}