import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuizEngine quizEngine = new QuizEngine();

        quizEngine.showWelcomeBanner();
        quizEngine.play(scanner, true, true);
        quizEngine.runPostGameLoop(scanner);

        scanner.close();
    }
}