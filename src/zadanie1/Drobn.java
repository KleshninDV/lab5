package zadanie1;

import java.util.Objects;

// Класс Дробь с кэшированием значения
public class Drobn implements IDrobn {

    private int numerator; // числитель
    private int denominator; // знаменатель
    private Double cachedValue; // закэшированное вещественное значение

    // Конструктор с проверкой знаменателя
    public Drobn(int numerator, int denominator) {
        if (denominator <= 0) {
            throw new IllegalArgumentException("Знаменатель должен быть положительным");
        }
        this.numerator = numerator;
        this.denominator = denominator;
        this.cachedValue = null; // значение еще не вычислено
    }

    // Возвращает вещественное значение дроби, кэшируя результат
    @Override
    public double getValue() {
        if (cachedValue == null) {
            cachedValue = (double) numerator / denominator;
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        this.numerator = numerator;
        cachedValue = null; // сброс кэша
    }

    @Override
    public void setDenominator(int denominator) {
        if (denominator <= 0) {
            throw new IllegalArgumentException("Знаменатель должен быть положительным");
        }
        this.denominator = denominator;
        cachedValue = null; // сброс кэша
    }

    // Возвращает строковое представление "числитель/знаменатель"
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    // Дроби равны, если их значения одинаковы
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Drobn)) {
            return false;
        }
        Drobn drobn = (Drobn) o;
        return numerator * drobn.denominator == denominator * drobn.numerator;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }
}
