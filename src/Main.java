public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Odev 1 | Ramazan Faruk Turkeli | 250053436");
        System.out.println();

        System.out.println("--- TARAYICI GECMISI ---");
        BrowserHistory browser = new BrowserHistory("https://alanya.edu.tr");
        browser.printState();

        browser.visit("https://obs.alanya.edu.tr");
        browser.printState();

        browser.visit("https://github.com");
        browser.printState();

        browser.visit("https://stackoverflow.com");
        browser.printState();

        browser.visit("https://docs.oracle.com");
        browser.printState();

        browser.back();
        browser.printState();

        browser.back();
        browser.printState();

        browser.forward();
        browser.printState();

        browser.visit("https://wikipedia.org");
        browser.printState();

        while (browser.back()) {
            browser.printState();
        }
        browser.printState();

        try {
            browser.visit("http://guvensiz-site.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Hata yakalandi: " + e.getMessage());
        }
        browser.printState();

        System.out.println();
        System.out.println("--- INDIRME YONETICISI ---");
        DownloadManager manager = new DownloadManager();
        manager.printState();

        manager.add(new Download("Analiz.pdf", 10));
        manager.printState();

        manager.add(new Download("Bildiri.docx", 15));
        manager.printState();

        manager.add(new Download("Cizim.png", 8));
        manager.printState();

        manager.add(new Download("DersNotu.pdf", 20));
        manager.printState();

        // 5. eklemede kapasite 4'ten 8'e cikar
        manager.add(new Download("Egitim.mp4", 50));
        manager.printState();

        manager.add(new Download("Fatura.pdf", 5));
        manager.printState();

        // 3 indirme islenir
        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        // 3 yeni indirme eklenir (dizinin sonuna gelip basa doner)
        manager.add(new Download("Grafik.svg", 12));
        manager.printState();

        manager.add(new Download("Harita.jpg", 18));
        manager.printState();

        manager.add(new Download("Istatistik.xlsx", 25));
        manager.printState();

        // Kalan 6 indirme islenir
        for (int i = 0; i < 6; i++) {
            manager.processNext();
            manager.printState();
        }

        // Bos kuyrukta bir kez daha cagirilir
        manager.processNext();
        manager.printState();
    }
}