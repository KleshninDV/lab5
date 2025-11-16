import zadanie1.*;
import zadanie2.*;
import zadanie3.*;
import zadanie4.*;
import zadanie5.*;
import zadanie6.*;
import zadanie7.*;

import java.io.FileNotFoundException;
import java.util.*;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Scanner scanner = new Scanner(System.in);

        // ЗАДАНИЕ 1: ДРОБЬ
        System.out.println(" ЗАДАНИЕ 1: Дробь ");
        System.out.print("Введите числитель дроби: ");
        int numerator = scanner.nextInt();
        System.out.print("Введите знаменатель дроби (положительное число): ");
        int denominator = scanner.nextInt();

        Drobn drobn = new Drobn(numerator, denominator);
        System.out.println("Введённая дробь: " + drobn + ", значение: " + drobn.getValue());

        // ЗАДАНИЕ 2: КОТ И МЯУКАНЬЕ
        System.out.println("\n ЗАДАНИЕ 2: Кот и мяуканье ");
        Cat cat = new Cat("Мурзик"); // создаём кота с именем Мурзик
        Funs.meowsCare(cat); // вызываем метод, который заставляет кота мяукать 5 раз
        System.out.println("Кот мяукал " + cat.getMeowCount() + " раз");

        // ЗАДАНИЕ 3: СПИСОК
        System.out.println("\n ЗАДАНИЕ 3: Работа со списком ");
        System.out.print("Введите количество элементов списка: ");
        int listSize = scanner.nextInt();

        List<Integer> list = new ArrayList<>();
        System.out.println("Введите элементы списка через Enter:");
        for (int i = 0; i < listSize; i++) {
            list.add(scanner.nextInt());
        }

        System.out.print("Введите элемент E, после которого вставлять копию списка: ");
        int e = scanner.nextInt();

        ListUtils.insertAfterFirstOccurrence(list, e);
        System.out.println("Результирующий список: " + list);

        // ЗАДАНИЕ 4: АБИТУРИЕНТЫ
        System.out.println("\n ЗАДАНИЕ 4: Допущенные абитуриенты ");
        // Файл "applicants.txt" должен находиться в корне проекта
        UniversityAdmission.printAllowed("applicants.txt");

        // ЗАДАНИЕ 5: РУССКИЙ АЛФАВИТ
        System.out.println("\n ЗАДАНИЕ 5: Не встречающиеся буквы русского алфавита ");
        // Файл "text.txt" должен содержать текст на русском языке
        int missing = RussianAlphabetUtils.countMissingLetters("text.txt");
        System.out.println("Количество букв, которых нет в тексте: " + missing);

        // ЗАДАНИЕ 6: ОЧЕРЕДЬ
        System.out.println("\n ЗАДАНИЕ 6: Очередь из списка ");
        System.out.print("Введите количество элементов списка для очереди: ");
        int n = scanner.nextInt();

        List<Integer> numbers = new ArrayList<>();
        System.out.println("Введите элементы списка:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        Queue<Integer> queue = QueueUtils.buildQueue(numbers);
        System.out.println("Очередь: " + queue);

        // ЗАДАНИЕ 7: СТРИМЫ И ЛОМАНАЯ ЛИНИЯ
        System.out.println("\n ЗАДАНИЕ 7: Стрим и Polyline ");
        List<Point> points = Arrays.asList(
                new Point(1, -2),
                new Point(1, -2), // дубликат
                new Point(3, 4),
                new Point(0, -1)
        );
        Polyline polyline = PointStreamUtils.processPoints(points);
        System.out.println("Обработанная ломаная линия: " + polyline);

        System.out.println("\n ВСЕ ЗАДАНИЯ ВЫПОЛНЕНЫ ");

        scanner.close();
    }
}
