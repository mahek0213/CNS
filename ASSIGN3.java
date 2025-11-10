import java.util.Scanner;

public class ASSIGN3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Custom Encryption / Decryption Program =====");

        // Get input text and key
        System.out.print("Enter text (UPPERCASE only): ");
        String text = sc.nextLine();

        System.out.print("Enter key (number): ");
        int key = sc.nextInt();

        // Encrypt
        String encrypted = encryptText(text, key);
        System.out.println("Encrypted Text: " + encrypted);

        // Decrypt
        String decrypted = decryptText(encrypted, key);
        System.out.println("Decrypted Text: " + decrypted);

        sc.close();
    }

    // ---------- ENCRYPTION ----------
    // Formula: E = (P + key + i) % 26, then reverse entire text
    static String encryptText(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                int plain = ch - 'A';
                int cipher = (plain + key + i) % 26;
                result.append((char) (cipher + 'A'));
            } else {
                result.append(ch);
            }
        }

        // 🔁 Reverse for extra complexity
        return result.reverse().toString();
    }

    // ---------- DECRYPTION ----------
    // Reverse first, then use D = (C - key - i + 26) % 26
    static String decryptText(String text, int key) {
        // Reverse back first
        String reversed = new StringBuilder(text).reverse().toString();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {
            char ch = reversed.charAt(i);

            if (Character.isUpperCase(ch)) {
                int cipher = ch - 'A';
                int plain = (cipher - key - i + 26) % 26;
                result.append((char) (plain + 'A'));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
