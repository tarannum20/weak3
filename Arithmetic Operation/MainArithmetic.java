import java.util.Scanner;
import arithmatic.Add;
import arithmatic.Subtract;
import arithmatic.Multiply;
import arithmatic.Divide;

public class MainArithmetic {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        Add addObj = new Add();
        Subtract subObj = new Subtract();
        Multiply mulObj = new Multiply();
        Divide divObj = new Divide();

        System.out.println("\nArithmetic Operations:");
        System.out.println("Addition: " + addObj.add(a, b));
        System.out.println("Subtraction: " + subObj.subtract(a, b));
        System.out.println("Multiplication: " + mulObj.multiply(a, b));
        System.out.println("Division: " + divObj.divide(a, b));

        sc.close();
    }
}
