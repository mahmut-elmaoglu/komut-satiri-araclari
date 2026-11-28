#include <algorithm>
#include <cctype>
#include <cstdint>
#include <filesystem>
#include <iostream>
#include <map>
#include <string>
#include <vector>

namespace fs = std::filesystem;
struct Grup {
    std::uintmax_t adet = 0;
    std::uintmax_t bayt = 0;
};

int main(int argc, char** argv) {
    if (argc != 2) {
        std::cerr << "Kullanim: rapor KLASOR\n";
        return 1;
    }
    try {
        fs::path kok(argv[1]);
        if (!fs::is_directory(kok)) {
            std::cerr << "Gecerli bir klasor girin.\n";
            return 1;
        }
        std::map<std::string, Grup> gruplar;
        Grup toplam;
        for (const auto& dosya : fs::recursive_directory_iterator(kok)) {
            if (!fs::is_regular_file(dosya.symlink_status())) continue;
            auto uzanti = dosya.path().extension().string();
            std::transform(uzanti.begin(), uzanti.end(), uzanti.begin(),
                [](unsigned char c) { return static_cast<char>(std::tolower(c)); });
            auto& grup = gruplar[uzanti.empty() ? "(uzantisiz)" : uzanti];
            auto boyut = dosya.file_size();
            grup.adet++;
            grup.bayt += boyut;
            toplam.adet++;
            toplam.bayt += boyut;
        }
        std::vector<std::pair<std::string, Grup>> satirlar(gruplar.begin(), gruplar.end());
        std::sort(satirlar.begin(), satirlar.end(), [](const auto& a, const auto& b) {
            if (a.second.bayt != b.second.bayt) return a.second.bayt > b.second.bayt;
            return a.first < b.first;
        });
        std::cout << "Uzanti\tDosya\tBayt\n";
        for (const auto& [ad, grup] : satirlar)
            std::cout << ad << '\t' << grup.adet << '\t' << grup.bayt << '\n';
        std::cout << "TOPLAM\t" << toplam.adet << '\t' << toplam.bayt << '\n';
    } catch (const fs::filesystem_error& hata) {
        std::cerr << "Klasor okunamadi: " << hata.what() << '\n';
        return 1;
    }
}
