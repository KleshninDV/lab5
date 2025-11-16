package zadanie4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

// Класс для обработки абитуриентов и проверки допуска к экзаменам
public class UniversityAdmission {

    public static void printAllowed(String fileName) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(fileName));
        int n = Integer.parseInt(scanner.nextLine()); // читаем количество абитуриентов
        Map<String, int[]> applicants = new HashMap<>();

        // Чтение данных абитуриентов
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" "); // Разбиваем строку на части по пробелу:
            String fullName = parts[0] + " " + parts[1]; // Создаём полное имя абитуриента, соединяя фамилию и имя
            int[] scores = new int[] {
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]),
                    Integer.parseInt(parts[4])
            };
            applicants.put(fullName, scores);
        }

        // Вывод абитуриентов, допущенных к экзаменам
        applicants.forEach((name, scores) -> {
            if (scores[0] >= 30 && scores[1] >= 30 && scores[2] >= 30
                    && (scores[0] + scores[1] + scores[2]) >= 140) {
                System.out.println(name);
            }
        });
    }
}
