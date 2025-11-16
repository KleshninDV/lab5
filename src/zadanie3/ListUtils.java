package zadanie3;

import java.util.List;
import java.util.ArrayList;

// Вспомогательный класс для работы со списком
public class ListUtils {

    /**
     * Вставляет все элементы списка L после первого вхождения элемента E
     */
    public static <T> void insertAfterFirstOccurrence(List<T> list, T element) {
        int index = list.indexOf(element);
        if (index != -1) {
            List<T> copy = new ArrayList<>(list); // создаем копию списка
            list.addAll(index + 1, copy); // вставляем копию после первого вхождения
        }
    }
}
