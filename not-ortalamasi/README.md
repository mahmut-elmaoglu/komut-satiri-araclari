# Kredi ağırlıklı not ortalaması

Bir dönem için her dersin 100 üzerinden notunu kredisiyle çarpar, toplamı kredi toplamına böler. Aynı tabloyu farklı notlarla kaydederek olası sonuçları karşılaştırabilirsin.

Java 17 veya daha yenisiyle bu klasörde çalıştır:

```sh
java NotOrtalamasi.java dersler.tsv
```

Örnek çıktı: `3 ders | 9 kredi | Ortalama: 81,11 / 100`

Kendi tablonu hazırlarken her satıra ders adını, krediyi ve notu yaz. Sütunları sekmeyle ayır. Ondalık sayılarda virgül veya nokta kullanabilirsin. Boş satırlar ve `#` ile başlayan yorumlar atlanır. Geçersiz kayıt varsa araç satır numarasını bildirir. Sonuç 100 üzerindendir.
