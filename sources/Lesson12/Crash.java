package Lesson12;

public class Crash {

    public static int divide(int a, int b) {
        int result = -1;
        try {
            result = a / b;
        } catch (ArithmeticException e) {
            System.out.println(new ArithmeticException("Ошибка деления. На ноль делить нельзя!"));
        } finally {
            System.out.println("Деление завершено.");
        }
        return result;
    }

    public static void checkAge(int age) throws InvalidAgeException {
        if ((age < 1) || (age > 150)) {
            throw new InvalidAgeException("Возраст должен быть от 1 года до 150 лет!");
        }
        System.out.println("Проверка возраста прошла успешно!");
    }

    public static void main(String[] args) {
        System.out.println("1: деление");
        try {
            int a = 10;
            int b = 0;
            System.out.println(a / b);  // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("/");
        }
        System.out.println("Код после ошибки");


        // System.out.println("2: массив");
        // int[] data = {1, 2, 3};
        // System.out.println(data[3]);  // ArrayIndexOutOfBoundsException

        // System.out.println("3: формат");
        // int n = Integer.parseInt("12x");  // NumberFormatException

        // System.out.println("1: деление");
        // int a = 10;
        // int b = 0;
        // System.out.println("Результат деления: " + divide(a, b));

        checkAge(37);
        try {
            checkAge(177);
        } catch (InvalidAgeException e) {
            System.out.println(e);
            System.out.println(e.getMessage());
        } finally {
            System.out.println("финальный блок!");
        }
        
    }
}

class InvalidAgeException extends RuntimeException {
    InvalidAgeException(String message) {
        super(message);
    }
    
}
