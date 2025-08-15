import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizApp {

    // Model class representing a question
    static class Question {
        String prompt;
        List<String> options;
        int correctIndex;

        public Question(String prompt, List<String> options,
                        int correctIndex) {
            this.prompt = prompt;
            this.options = options;
            this.correctIndex = correctIndex;
        }

        public boolean isCorrect(int userChoice) {
            return userChoice == correctIndex;
        }
    }

    public static void main(String[] args) {
        List<Question> questions = new ArrayList<>();

        // Add questions
        questions.add(new Question(
                "What is the capital of France?",
                List.of("A. Berlin", "B. Madrid", "C. Paris", "D. Rome"),
                3 // C is correct (1-indexed)
        ));

        questions.add(new Question(
                "Which language runs in a web browser?",
                List.of("A. Java", "B. C++", "C. Python", "D. JavaScript"),
                4 // D is correct
        ));

        questions.add(new Question(
                "What is 6 * 7?",
                List.of("A. 42", "B. 36", "C. 56", "D. 48"),
                1 // A is correct
        ));

        int score = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Java Quiz!\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.prompt);
            for (String opt : q.options) {
                System.out.println(opt);
            }

            int choice = 0;
            while (choice < 1 || choice > q.options.size()) {
                System.out.print("Your answer (choose 1–" + q.options.size() + "): ");
                String input = scanner.nextLine().trim();
                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    // ignore; will prompt again
                }
            }

            if (q.isCorrect(choice)) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Incorrect—correct answer was option " +
                    q.correctIndex + ".\n");
            }
        }

        scanner.close();

        System.out.printf("Quiz completed! Your score: %d out of %d%n",
                          score, questions.size());
    }
}
