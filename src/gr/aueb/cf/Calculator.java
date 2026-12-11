package gr.aueb.cf;

public class Calculator {

    public int multiply(int a, int b) {
        if (b == 0) return 0;
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }

    public int add(int a, int b) {
        return a + b;
    }
}
