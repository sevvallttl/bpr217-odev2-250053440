public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Odev 2 | Sevval Tutal | 250053440");
        System.out.println();


        Gonderi[] gonderiler = new Gonderi[8];
        gonderiler[0] = new StandartGonderi("KG100001", "Ahmet Yilmaz", "Mehmet Kaya", 3.5);
        gonderiler[1] = new StandartGonderi("KG100002", "Ayse Demir", "Fatma Celik", 10.0);
        gonderiler[2] = new EkspresGonderi("KG200001", "Can Ozturk", "Zeynep Arslan", 2.0, true);
        gonderiler[3] = new EkspresGonderi("KG200002", "Elif Sahin", "Burak Yildiz", 4.5, false);
        gonderiler[4] = new SogukZincirGonderi("KG300001", "Eczane Hayat", "Sehir Hastanesi", 5.0, -10);
        gonderiler[5] = new SogukZincirGonderi("KG300002", "Taze Gida", "Market Merkez", 12.0, 4);
        gonderiler[6] = new UluslararasiGonderi("KG400001", "Mert Kara", "John Smith", 3.0, "Almanya", 120.0);
        gonderiler[7] = new UluslararasiGonderi("KG400002", "Selin Acar", "Maria Garcia", 6.0, "Ispanya", 180.0);


        for (int i = 0; i < gonderiler.length; i++) {
            gonderiler[i].etiketYazdir();
        }

        double toplamCiro = 0;
        double enYuksekUcret = gonderiler[0].ucretHesapla();
        String enPahaliTakipNo = gonderiler[0].getTakipNo();
        int toplamTeslimGunu = 0;

        for (int i = 0; i < gonderiler.length; i++) {
            double guncelUcret = gonderiler[i].ucretHesapla();
            toplamCiro += guncelUcret;
            toplamTeslimGunu += gonderiler[i].teslimGunu();

            if (guncelUcret > enYuksekUcret) {
                enYuksekUcret = guncelUcret;
                enPahaliTakipNo = gonderiler[i].getTakipNo();
            }
        }

        double ortalamaGun = (double) toplamTeslimGunu / gonderiler.length;

        System.out.println("Toplam Ciro: " + toplamCiro + " TL");
        System.out.println("En Pahali Gonderi Takip No: " + enPahaliTakipNo);
        System.out.println("Ortalama Teslim Suresi: " + ortalamaGun + " gun");

        int ayniGunEkspresSayisi = 0;
        for (int i = 0; i < gonderiler.length; i++) {
            if (gonderiler[i] instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[i];
                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Ayni Gun Teslim Ekspres Sayisi: " + ayniGunEkspresSayisi);

        double indirimliUcret = gonderiler[2].ucretHesapla(15);
        System.out.println(gonderiler[2].getTakipNo() + " icin %15 indirimli ucret: " + indirimliUcret + " TL");

        // Gonderi hatali = new Gonderi("KG000001", "Ali Kaya", "Ayse Demir", 2.0);
    }
}