package zadanie7;

import java.util.List;

// Класс ломаной линии
public class Polyline {

    private final List<Point> points; // точки ломаной линии

    public Polyline(List<Point> points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Линия " + points; // вывод всех точек
    }
}
