
public class StringBuilderUtil {

    public static void main(String[] args) {

        System.out.println("--- 1. StringBuilder Obyektinin Yaradılması ---");

        // Boş bir StringBuilder yaradırıq. Başlanğıc tutumu (capacity) adətən 16 simvoldur.
        StringBuilder sb = new StringBuilder();
        System.out.println("Boş StringBuilder yaradıldı.");
        System.out.println("Uzunluq (length): " + sb.length());     // İçindəki simvol sayı: 0
        System.out.println("Tutum (capacity): " + sb.capacity()); // Yaddaşda ayrılan yer: 16

        // Başlanğıc mətn ilə StringBuilder yaratmaq
        StringBuilder cumle = new StringBuilder("Salam Dünya");
        System.out.println("\nBaşlanğıc mətnlə yaradıldı: " + cumle);
        System.out.println("Uzunluq: " + cumle.length());
        System.out.println("Tutum: " + (cumle.capacity())); // Başlanğıc tutum + mətnin uzunluğu

        System.out.println("\n--- 2. Mətn Əlavə Etmə (.append()) ---");
        // .append() metodu ən çox istifadə olunan metoddur. Mətnin sonuna yeni məlumatlar əlavə edir.
        cumle.append("! ");                  // String əlavə etmək
        cumle.append("Bu gün ");             // Zəncirvari əlavə etmək üçün obyekti geri qaytarır
        cumle.append(2025)                   // int əlavə etmək
                .append("-ci ildir.");          // Zəncirvari (chaining) davam edir
        cumle.append(' ');
        cumle.append(true);                  // boolean əlavə etmək

        System.out.println("append() sonrası nəticə: " + cumle);


        System.out.println("\n--- 3. Müəyyən İndeksə Mətn Daxil Etmə (.insert()) ---");
        // .insert(index, data) metodu, göstərilən indeksdən başlayaraq yeni məlumat daxil edir.
        // "Salam" (indeks 0-4) və "Dünya" (indeks 6-10) sözlərinin arasına (indeks 6) "gözəl" sözünü əlavə edək.
        cumle.insert(6, "gözəl ");
        System.out.println("insert() sonrası nəticə: " + cumle);


        System.out.println("\n--- 4. Mətn Hissəsini Əvəz Etmə (.replace()) ---");
        // .replace(start, end, str) metodu, [start] indeksindən [end-1] indeksinə qədər olan hissəni
        // verilən yeni string ilə əvəz edir.
        // "2025" sözünü "möhtəşəm" sözü ilə əvəz edək.
        int startIndex = cumle.indexOf("2025");
        int endIndex = startIndex + 4;
        cumle.replace(startIndex, endIndex, "möhtəşəm");
        System.out.println("replace() sonrası nəticə: " + cumle);


        System.out.println("\n--- 5. Mətn Hissəsini Silmə (.delete() və .deleteCharAt()) ---");
        // .delete(start, end) metodu, [start] indeksindən [end-1] indeksinə qədər olan hissəni silir.
        // Sonda əlavə etdiyimiz " true" hissəsini silək.
        int trueIndex = cumle.indexOf(" true");
        cumle.delete(trueIndex, cumle.length());
        System.out.println("delete() sonrası nəticə: " + cumle);

        // .deleteCharAt(index) metodu yalnız bir simvolu silir.
        // Ən sondakı nöqtəni silək.
        cumle.deleteCharAt(cumle.length() - 1);
        System.out.println("deleteCharAt() sonrası nəticə: " + cumle);


        System.out.println("\n--- 6. Simvolu Dəyişmə (.setCharAt()) ---");
        // .setCharAt(index, char) metodu verilən indeksdəki simvolu yeni simvol ilə əvəz edir.
        // İlk hərfi kiçik 's' hərfi ilə əvəz edək.
        cumle.setCharAt(0, 's');
        System.out.println("setCharAt() sonrası nəticə: " + cumle);


        System.out.println("\n--- 7. Mətni Tərsinə Çevirmə (.reverse()) ---");
        // .reverse() metodu bütün simvol ardıcıllığını tərsinə çevirir.
        cumle.reverse();
        System.out.println("reverse() sonrası nəticə: " + cumle);
        // Düzgün vəziyyətə qaytaraq
        cumle.reverse();
        System.out.println("Yenidən reverse() sonrası: " + cumle);


        System.out.println("\n--- 8. StringBuilder-i Adi String-ə Çevirmə (.toString()) ---");
        // Bütün dəyişikliklər bitdikdən sonra, nəticəni adi bir String obyektinə çevirmək lazımdır.
        String yekunNetice = cumle.toString();
        System.out.println("Yekun String nəticə: " + yekunNetice);
        System.out.println("Nəticənin tipi: " + yekunNetice.getClass().getSimpleName());

    }
}