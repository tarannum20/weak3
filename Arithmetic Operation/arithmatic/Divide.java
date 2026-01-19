package arithmatic;

public class Divide {
    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Division by zero is not allowed");
            return 0;
        }
        return (double) a / b;
    }
}
