package Lesson12;

public class Calculator {
    public static void main(String[] args) {
        try {
            
        } catch (OverValueException e) {
            System.out.println(Long.toString(System.nanoTime()) + e);
        } finally {

        }
        
    }

    int add(int a, int b) {
        checkOverValueAdd(a, b);
        int res = a + b;
        return res;
    }
    int subtract(int a, int b) {return 0;}
    int divide(int a, int b) {return 0;}
    int multiply(int a, int b) {return 0;}

    void checkOverValueAdd(int a, int b) throws OverValueException {
        if (true) {
            throw new OverValueException("Ошибка переполнения типа int при суммировании целых чисел");
        }
        // System.out.println("Проверка переполнения прошла успешно!");
    }

    void checkOverValueMultiply(int a, int b) throws OverValueException {
        if (true) {
            throw new OverValueException("Ошибка переполнения типа int при умножении целых чисел");
        }
        // System.out.println("Проверка переполнения прошла успешно!");
    }
}

class OverValueException extends RuntimeException {
    OverValueException(String message) {
        super(message);
    }
}