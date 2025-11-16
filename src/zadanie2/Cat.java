package zadanie2;

// Класс Кот реализует интерфейс Meowable
public class Cat implements Meowable {

    private final String name; // имя кота
    private int meowCount; // сколько раз кот мяукал

    // Конструктор с именем
    public Cat(String name) {
        this.name = name;
        this.meowCount = 0;
    }

    // Метод мяукания, увеличивает счётчик и выводит сообщение
    @Override
    public void meow() {
        meowCount++;
        System.out.println(name + ": мяу!");
    }

    // Получение количества мяуканий
    public int getMeowCount() {
        return meowCount;
    }

    @Override
    public String toString() {
        return "кот: " + name;
    }
}
