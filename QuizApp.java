import java.util.Scanner;

class Question {
    String questionText;
    String[] options;
    char correctOption;

    public Question(String questionText, String[] options, char correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    public boolean isCorrect(char userAnswer) {
        return Character.toUpperCase(userAnswer) == correctOption;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define quiz questions
        Question[] quiz = {
            new Question(
                "What is the capital of France?",
                new String[] { "A. Berlin", "B. Madrid", "C. Paris", "D. Rome" },
                'C'
            ),
            new Question(
                "Which planet is known as the Red Planet?",
                new String[] { "A. Earth", "B. Mars", "C. Jupiter", "D. Venus" },
                'B'
            ),
            new Question(
                "What is the largest mammal?",
                new String[] { "A. Elephant", "B. Giraffe", "C. Blue Whale", "D. Whale Shark" },
                'C'
            ),
            new Question(
                "Who wrote 'Romeo and Juliet'?",
                new String[] { "A. William Wordsworth", "B. William Shakespeare", "C. John Milton", "D. Charles Dickens" },
                'B'
            ),
            new Question(
                "What is the chemical symbol for water?",
                new String[] { "A. O2", "B. H", "C. CO2", "D. H2O" },
                'D'
            )
        };

        int score = 0;

        System.out.println("🎉 Welcome to the Online Quiz App!");
        System.out.println("----------------------------------\n");

        // Loop through questions
        for (int i = 0; i < quiz.length; i++) {
            Question q = quiz[i];
            System.out.println("Question " + (i + 1) + ": " + q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A, B, C, D): ");
            char userAnswer = scanner.next().charAt(0);

            if (q.isCorrect(userAnswer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! The correct answer was " + q.correctOption + ".\n");
            }
        }

        System.out.println("----------------------------------");
        System.out.println("🎯 You scored " + score + " out of " + quiz.length);
        System.out.println("Thank you for playing the quiz! 🎓");

        scanner.close();
    }
}
