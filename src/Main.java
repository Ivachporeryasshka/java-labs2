import collections.Task01Collections;
import primes.Task02Primes;
import humans.Task03Humans;
import words.Task04WordFrequency;
import mapswap.Task05MapSwap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        String help = """
                =====================================
                Лабораторная №2: Коллекции
                1 - методы Collections
                2 - генератор простых чисел
                3 - множества и компараторы
                4 - частота слов
                5 - обмен ключей и значений
                0 - выход
                =====================================
                """;
        System.out.println(help);
        do {
            System.out.print("Номер (0-5): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Не число!");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            String msg = switch (choice) {
                case 1 -> { new Task01Collections().run(); yield "Задание 1"; }
                case 2 -> { new Task02Primes().run(); yield "Задание 2"; }
                case 3 -> { new Task03Humans().run(); yield "Задание 3"; }
                case 4 -> { new Task04WordFrequency().run(); yield "Задание 4"; }
                case 5 -> { new Task05MapSwap().run(); yield "Задание 5"; }
                case 0 -> "Выход";
                default -> "Нет такого";
            };
            System.out.println(msg + "\n");
        } while (choice != 0);
        scanner.close();
    }
}