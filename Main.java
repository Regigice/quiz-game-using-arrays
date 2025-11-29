import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] questions = {
            "What is the main function of a router?",
            "What is gas used for?",
            "When was Jesus born?",
            "Is AI taking over?",
            "What are fruits?"
        };

        String[][] options = {
            {"1. storing files", "2. encrypting data", "3. directing internet traffic", "4. managing passwords"},
            {"1. used for animal life", "2. to breathe", "3. to reproduce", "4. to die"},
            {"1. born in 188", "2. born in 166", "3. born in 1998", "4. 6 BC or 4 BC"},
            {"1. AI is taking over", "2. AI isn't", "3. maybe", "4. AI will not take over jobs"},
            {"1. edible plants", "2. minerals", "3. machines", "4. vehicles"}
        };

        int[] answers = {3, 1, 4, 2, 1}; // example correct indices
        int score = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Java quiz game!");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQuestion " + (i + 1) + ": " + questions[i]);
            for (String opt : options[i]) {
                System.out.println(opt);
            }

            System.out.print("Your answer (enter the option number): ");
            int guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. The correct answer was option " + answers[i] + ".");
            }
        }

        System.out.println("\nQuiz finished. Your score: " + score + " out of " + questions.length);
        scanner.close();
    }
}
