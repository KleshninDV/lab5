package zadanie2;

// Вспомогательный класс с методом, который вызывает мяуканье 5 раз
public class Funs {

    public static void meowsCare(Meowable m) {
        for (int i = 0; i < 5; i++) {
            m.meow(); // вызываем мяуканье
        }
    }
}
