package zadanie5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;

// Класс для подсчёта отсутствующих букв русского алфавита
public class RussianAlphabetUtils {

    private static final String ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";

    public static int countMissingLetters(String fileName) throws FileNotFoundException {
        Set<Character> present = new HashSet<>(); // множество уникальных символов, без повторов
        Scanner scanner = new Scanner(new File(fileName));
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().toLowerCase(); // приводим текст к нижнему регистру
            for (char c : line.toCharArray()) { // Перебираем каждый символ c в массиве символов
                if (ALPHABET.indexOf(c) >= 0) {
                    present.add(c); // добавляем буквы, которые встречаются
                }
            }
        }
        return ALPHABET.length() - present.size(); // количество отсутствующих
    }
}
