package Java_Lab6;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Translator translator = new Translator();

        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("java", "джава");
        translator.addWord("i", "я");
        translator.addWord("love", "люблю");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Меню Перекладача ---");
            System.out.println("1. Додати нове слово");
            System.out.println("2. Перекласти фразу з англійської");
            System.out.println("3. Вийти");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Введіть англійське слово: ");
                    String eng = scanner.nextLine();
                    System.out.print("Введіть український переклад: ");
                    String ukr = scanner.nextLine();

                    translator.addWord(eng, ukr);
                    System.out.println("Слово '" + eng + "' успішно додано!");
                    break;

                case "2":
                    System.out.print("Введіть фразу англійською: ");
                    String phrase = scanner.nextLine();

                    String translation = translator.translate(phrase);

                    System.out.println("Переклад: " + translation);
                    break;

                case "3":
                    System.out.println("До побачення!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Невірний вибір. Будь ласка, оберіть 1, 2 або 3.");
            }
        }
    }
}
