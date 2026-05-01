import java.util.*;

public class task2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            String input = sc.nextLine();

            if (input == null || input.trim().isEmpty()) {
                throw new Exception("Error: Input is null or empty.");
            }

            int n;

            try {
                n = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                throw new Exception("Error: Invalid integer input.");
            }

            if (n < 0) {
                throw new Exception("Error: Negative number not allowed.");
            }

            long fact = 1;

            for (int i = 1; i <= n; i++) {
                fact *= i;

                if (fact < 0) { // overflow check
                    throw new Exception("Error: Integer overflow occurred.");
                }
            }

            System.out.println("Factorial = " + fact);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}