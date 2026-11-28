# Klasör kullanım raporu

Bir klasörde ve alt klasörlerinde dosya uzantısı başına toplam dosya sayısını ve bayt miktarını gösterir. En fazla yer kaplayan tür ilk sırada görünür. Program yalnızca dosya bilgilerini okur.

C++17 destekli bir GCC ile bu klasörde derle ve incelemek istediğin klasörün yolunu ver:

```sh
g++ -std=c++17 -O2 rapor.cpp -o rapor.exe
./rapor.exe "../not-ortalamasi"
```

Örneğin 4 baytlık bir `a.txt`, 2 baytlık bir `b.TXT` ve 3 baytlık uzantısız bir dosya için çıktı:

```text
Uzanti       Dosya  Bayt
.txt         2      6
(uzantisiz)  1      3
TOPLAM       3      9
```

Boyutlar dosyaların mantıksal boyutlarıdır. Sembolik bağlantılar atlanır. Bir klasöre erişilemezse program hata bildirir. Çıktı sekmelerle ayrılır ve bir tabloya aktarılabilir.
