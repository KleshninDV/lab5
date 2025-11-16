package zadanie6;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Класс для работы с очередью
public class QueueUtils {

    /**
     * Построить очередь из списка L по принципу L + обратный порядок L
     */
    public static <T> Queue<T> buildQueue(List<T> list) {
        Queue<T> queue = new LinkedList<>();
        queue.addAll(list); // добавляем элементы в прямом порядке
        for (int i = list.size() - 1; i >= 0; i--) {
            queue.add(list.get(i)); // добавляем элементы в обратном порядке
        }
        return queue;
    }
}
