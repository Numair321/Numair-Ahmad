import java.util.Scanner;
import java.util.*;

class Calculator {
    double a, b;
    char op;
    public Calculator(double a, double b, char op) {
        this.a = a;
        this.b = b;
        this.op = op;
    }
    public void calculator() {
        switch (op) {
            case '+':
                System.out.println("Addition: " + (a + b));
                break;
            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;
            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;
            case '/':
                if (b != 0)
                    System.out.println("Division: " + (a / b));
                else
                    System.out.println("Error: Division by zero!");
                break;
            default:
                System.out.println("Invalid operation type!");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter the operator (+, -, *, /): ");
        char op = sc.next().charAt(0);   
        Calculator ans = new Calculator(a, b, op);
        ans.calculator();

    }
}
