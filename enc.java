import java.util.Scanner;

public class FileEncrypter {
    public static String xorCipher(String input, String key) {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            output.append((char) (input.charAt(i) ^ key.charAt(i % key.length())));
        }
        return output.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Шифровальщик текста (XOR)");
        System.out.println("1. Зашифровать");
        System.out.println("2. Расшифровать");
        System.out.print("Выберите действие (1 или 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Очистка буфера

        if (choice != 1 && choice != 2) {
            System.out.println("Неверный выбор.");
            return;
        }

        System.out.print("Введите текст: ");
        String text = scanner.nextLine();
        System.out.print("Введите ключ: ");
        String key = scanner.nextLine();

        if (key.isEmpty()) {
            System.out.println("Ошибка: Ключ не может быть пустым.");
            return;
        }

        String result = xorCipher(text, key);
        if (choice == 1) {
            System.out.println("Зашифрованный текст: " + result);
        } else {
            System.out.println("Расшифрованный текст: " + result);
        }
    }
}
