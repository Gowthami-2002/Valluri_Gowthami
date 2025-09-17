import java.util.Scanner;

class Calculator {
    double a, b;
    Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }
    public double calculate(String operation) {
        switch (operation.toLowerCase()) {
            case "add":
            case "+":
                return a + b;
            case "subtract":
            case "-":
                return a - b;
            case "multiply":
            case "*":
                return a * b;
            case "divide":
            case "/":
                if (b != 0) {
                    return a / b;
                } else {
                    throw new ArithmeticException("Division by zero is not allowed!");
                }
            default:
                throw new IllegalArgumentException("Invalid operation: " + operation);
        }
    }
}
public class Problem1 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number (a): ");
        double a = sc.nextDouble();
        System.out.print("Enter second number (b): ");
        double b = sc.nextDouble();
        sc.nextLine(); 
        System.out.print("Enter operation (add, subtract, multiply, divide or +, -, *, /): ");
        String operation = sc.nextLine();
        Calculator calc = new Calculator(a, b);
        try {
            double result = calc.calculate(operation);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}