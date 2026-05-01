import java.util.*;

public class task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a sentence: ");
            String sentence = sc.nextLine();

            if (sentence == null || sentence.trim().isEmpty()) {
                throw new Exception("Error: Input is null or empty.");
            }

            String[] words = sentence.trim().split("\\s+");

            if (words.length < 2) {
                throw new Exception("Error: Sentence must contain at least 2 words.");
            }

            // Example operation: reverse sentence
            StringBuilder sb = new StringBuilder();

            for (int i = words.length - 1; i >= 0; i--) {
                sb.append(words[i]).append(" ");
            }

            System.out.println("Modified Sentence: " + sb.toString().trim());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}