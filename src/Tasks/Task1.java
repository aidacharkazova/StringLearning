package Tasks;

import java.util.Arrays;

public class Task1 {

    public static String formatla(String[] sozler) {

        if (sozler == null || sozler.length == 0) {
            return "";
        }

        if (sozler.length == 1) {
            return sozler[0] + ".";
        }

        StringBuilder cumleBuilder = new StringBuilder();

        // 3. Döngü ilə elementlərin emalı
        // Döngünü sondan bir əvvəlki elementə qədər davam etdiririk.
        for (int i = 0; i < sozler.length - 1; i++) {
            cumleBuilder.append(sozler[i]); // Cari sözü əlavə et

            // Əgər element sondan bir əvvəlki elementdirsə, " və " əlavə et
            if (i == sozler.length - 2) {
                cumleBuilder.append(" və ");
            } else {
                // Əks halda (ortadakı elementlər üçün), vergül və boşluq əlavə et
                cumleBuilder.append(", ");
            }
        }

        // 4. Sonuncu elementin və nöqtənin əlavə edilməsi
        cumleBuilder.append(sozler[sozler.length - 1]); // Sonuncu sözü əlavə et
        cumleBuilder.append("."); // Cümləni nöqtə ilə bitir

        // 5. Nəticənin String olaraq qaytarılması
        return cumleBuilder.toString();
    }

    // Proqramın işini yoxlamaq üçün main metodu
    public static void main(String[] args) {
        String[] meyveler = {"Alma", "Armud", "Nar"};
        String[] idmanlar = {"Futbol", "Basketbol"};
        String[] tekSoz = {"Kitab"};
        String[] bosMassiv = {};

        System.out.println("Giriş: " + Arrays.toString(meyveler));
        System.out.println("Çıxış: " + formatla(meyveler)); // Gözlənilən nəticə: Alma, Armud və Nar.
        System.out.println("--------------------");

        System.out.println("Giriş: " + Arrays.toString(idmanlar));
        System.out.println("Çıxış: " + formatla(idmanlar)); // Gözlənilən nəticə: Futbol və Basketbol.
        System.out.println("--------------------");

        System.out.println("Giriş: " + Arrays.toString(tekSoz));
        System.out.println("Çıxış: " + formatla(tekSoz));    // Gözlənilən nəticə: Kitab.
        System.out.println("--------------------");

        System.out.println("Giriş: " + Arrays.toString(bosMassiv));
        System.out.println("Çıxış: " + formatla(bosMassiv));  // Gözlənilən nəticə: ""
        System.out.println("--------------------");
    }
}