package zadanie7;

import java.util.Objects;

// Класс точки на плоскости
public class Point {

    private final int x; // координата X
    private final int y; // координата Y

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}"; // текстовое представление
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Point)) { // Если объект o не является точкой Point, объекты не равны
            return false;
        }
        Point point = (Point) o;
        return x == point.x && y == point.y; // Две точки считаются равными, если их координаты X и Y одинаковы
    }

    @Override
    public int hashCode() { // создаёт уникальный хэш-код для точки на основе координат
        return Objects.hash(x, y);
    }
}
