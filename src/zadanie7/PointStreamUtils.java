package zadanie7;

import java.util.List;
import java.util.stream.Collectors;

// Вспомогательный класс для работы со стримами точек
public class PointStreamUtils {

    /**
     * Обрабатывает список точек:
     * - удаляет дубликаты
     * - сортирует по X
     * - отрицательные Y делает положительными
     * - возвращает Polyline
     */
    public static Polyline processPoints(List<Point> points) {
        List<Point> processed = points.stream()
                .distinct() // убираем дубликаты
                .map(p -> new Point(p.getX(), Math.abs(p.getY()))) // отрицательные Y -> положительные
                .sorted((p1, p2) -> Integer.compare(p1.getX(), p2.getX())) // сортировка по X
                .toList();
        return new Polyline(processed);
    }
}
