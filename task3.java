import java.util.*;

public class task3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            String a = sc.nextLine();

            System.out.print("Enter second number: ");
            String b = sc.nextLine();

            if (a == null || a.trim().isEmpty() || b == null || b.trim().isEmpty()) {
                throw new Exception("Error: Input is null or empty.");
            }

            double num1, num2;

            try {
                num1 = Double.parseDouble(a);
                num2 = Double.parseDouble(b);
            } catch (NumberFormatException e) {
                throw new Exception("Error: Invalid numeric input.");
            }

            System.out.print("Enter operation (+, -, *, /): ");
            char op = sc.next().charAt(0);

            double result;

            switch (op) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        throw new Exception("Error: Division by zero.");
                    }
                    result = num1 / num2;
                    break;
                default:
                    throw new Exception("Error: Invalid operator.");
            }

            System.out.println("Result = " + result);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}