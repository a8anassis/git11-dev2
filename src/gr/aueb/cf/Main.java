package gr.aueb.cf;

/**
 * Add method.
 */
public class Main {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = 0;
        int total  = 0;
        int divResult = 0;
        int sub = 0;
        Calculator calc = new Calculator();

        total = calc.multiply(a, b);
        divResult = calc.divide(a, b);

        System.out.println("Το αποτέλεσμα είναι: " + sum);
        System.out.println("Το αποτέλεσμα της διαίρεσης είναι: " + divResult);
        System.out.println("Το αποτέλεσμα της αφαίρεσης είναι: " + sub);
        System.out.println("Το αποτέλεσμα της πρόσθεσης Calculator είναι: " + total);
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int div(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}
