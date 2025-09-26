package Tasks;
import java.util.Scanner;

public class Task2 {


    public static boolean isPalindrom(String ifade) {

        String temizlenmisIfade = ifade.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        if (temizlenmisIfade.isEmpty()) {
            return true;
        }

        StringBuilder tersIfadeBuilder = new StringBuilder(temizlenmisIfade);

        tersIfadeBuilder.reverse();

        String tersIfade = tersIfadeBuilder.toString();

        return temizlenmisIfade.equals(tersIfade);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Zəhmət olmasa, yoxlamaq üçün bir cümlə və ya ifadə daxil edin:");
        String giris = scanner.nextLine();

        if (isPalindrom(giris)) {
            System.out.println("'" + giris + "' -> Bu ifadə palindromdur.");
        } else {
            System.out.println("'" + giris + "' -> Bu ifadə palindrom deyil.");
        }

        scanner.close();

        // Nümunələri test edək:
        System.out.println("\n--- Nümunə Yoxlamaları ---");
        String test1 = "A man, a plan, a canal: Panama";
        String test2 = "Madam, I'm Adam";
        String test3 = "Salam Dünya";

        System.out.println(test1 + " -> " + (isPalindrom(test1) ? "Palindromdur" : "Palindrom deyil"));
        System.out.println(test2 + " -> " + (isPalindrom(test2) ? "Palindromdur" : "Palindrom deyil"));
        System.out.println(test3 + " -> " + (isPalindrom(test3) ? "Palindromdur" : "Palindrom deyil"));
    }
}