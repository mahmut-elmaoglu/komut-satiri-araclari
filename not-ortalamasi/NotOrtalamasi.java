import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class NotOrtalamasi {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Kullanım: java NotOrtalamasi.java dersler.tsv");
            System.exit(1);
        }
        try {
            hesapla(Path.of(args[0]));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Hata: " + e.getMessage());
            System.exit(1);
        }
    }

    static void hesapla(Path dosya) throws IOException {
        BigDecimal agirlik = BigDecimal.ZERO;
        BigDecimal toplam = BigDecimal.ZERO;
        int satir = 0;
        int ders = 0;
        for (String veri : Files.readAllLines(dosya)) {
            satir++;
            if (veri.isBlank() || veri.stripLeading().startsWith("#")) continue;
            String[] alan = veri.split("\t", -1);
            if (alan.length != 3 || alan[0].isBlank()) {
                throw new IllegalArgumentException(satir + ". satırda ders adı, kredi ve not bekleniyor.");
            }
            BigDecimal kredi, puan;
            try {
                kredi = new BigDecimal(alan[1].trim().replace(',', '.'));
                puan = new BigDecimal(alan[2].trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(satir + ". satırdaki kredi veya not sayı değil.");
            }
            if (kredi.signum() <= 0 || puan.signum() < 0 || puan.compareTo(BigDecimal.valueOf(100)) > 0) {
                throw new IllegalArgumentException(satir + ". satırda kredi pozitif, not 0–100 arasında olmalı.");
            }
            agirlik = agirlik.add(kredi);
            toplam = toplam.add(kredi.multiply(puan));
            ders++;
        }
        if (ders == 0) throw new IllegalArgumentException("Dosyada ders bulunamadı.");
        System.out.printf(Locale.forLanguageTag("tr-TR"), "%d ders | %s kredi | Ortalama: %.2f / 100%n",
            ders, agirlik.stripTrailingZeros().toPlainString(), toplam.divide(agirlik, 2, RoundingMode.HALF_UP));
    }
}
