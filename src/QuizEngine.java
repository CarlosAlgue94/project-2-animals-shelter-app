import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    private static final int MIN_QUESTIONS = 5;
    private static final int MAX_QUESTIONS = 20;
    private static final String BAD_RESULT = "Every great pet guardian starts by learning! Keep exploring how to care for animals and why adoption changes lives.";
    private static final String REGULAR_RESULT = "Good start! You already know the basics of pet care, and with a little more practice you will be ready to give an adopted pet a wonderful home.";
    private static final String GOOD_RESULT = "Impressive job! You have strong knowledge about responsible pet ownership and what shelter animals need to thrive.";
    private static final String PERFECT_RESULT = "Outstanding! A 100% score—you are a true champion for animal welfare and responsible adoption!";

    private final QuestionBank questionBank;
    private final ArrayList<GameRecord> gameRecords;
    private String username = "";
    private String questionsCategory = "";

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.questionBank.loadQuestions();
        this.gameRecords = new ArrayList<>();
    }

    public void showWelcomeBanner() {
        System.out.println("~~~ Welcome to the Nous Colls Animal Shelter Responsible Tenancy Quiz ~~~");
    }

    public String askPostGameAction(Scanner scanner) {
        System.out.print("What do you want to do? (Play again | Exit) ");
        return scanner.nextLine().trim();
    }

    public void showInvalidCommandMessage() {
        System.out.println("Invalid command. Please enter Play again or Exit");
    }

    public void showStatistics() {
        for (GameRecord gameRecord : this.gameRecords) {
            System.out.println(gameRecord);
        }
    }

    public void showGoodbyeMessage() {
        System.out.println("Goodbye, and always adopt responsibly!");
    }

    public void runPostGameLoop(Scanner scanner) {
        boolean playersWantsToLeave = false;

        while (!playersWantsToLeave) {
            String command = askPostGameAction(scanner);
            if (command.equalsIgnoreCase("play again")) {
                boolean keepUsername = askYesOrNo(scanner, "Do you want to use the same username? (Yes | No)");
                boolean askNewUser = !keepUsername;
                boolean askNewCategory = true;

                if (keepUsername) {
                    boolean keepCategory = askYesOrNo(scanner, "Do you want to be asked about the same category? (Yes | No)");
                    askNewCategory = !keepCategory;
                }
                play(scanner, askNewUser, askNewCategory);
            } else if (command.equalsIgnoreCase("exit")) {
                playersWantsToLeave = true;
                showStatistics();
                showGoodbyeMessage();
            } else {
                showInvalidCommandMessage();
            }
        }
    }

    public void play(Scanner scanner, boolean askNewUser, boolean askNewCategory) {
        if (askNewUser || this.username.isEmpty()) {
            askUsername(scanner);
        }

        if (askNewCategory || this.questionsCategory.isEmpty()) {
            askCategory(scanner);
        }

        int questionsAmount = askQuestionsAmount(scanner);
        Question[] askedQuestions = this.questionBank.getRandomByCategory(this.questionsCategory, questionsAmount);
        int correctAnswers = 0;

        for (Question question : askedQuestions) {
            if (askQuestion(scanner, question)) {
                correctAnswers++;
            }
        }

        int incorrectAnswers = questionsAmount - correctAnswers;
        double percentageScore = calculateScore(correctAnswers, questionsAmount);

        printSummary(correctAnswers, incorrectAnswers, percentageScore);
        this.gameRecords.add(new GameRecord(this.username, correctAnswers, incorrectAnswers));
    }

    private int askQuestionsAmount(Scanner scanner) {
        String formattedCategory = formatCategoryName(this.questionsCategory);

        while (true) {
            System.out.print("How many questions from the " + formattedCategory + " category do you want? (" + MIN_QUESTIONS + " - " + MAX_QUESTIONS + "): ");
            try {
                int amount = Integer.parseInt(scanner.nextLine().trim());
                if (amount >= MIN_QUESTIONS && amount <= MAX_QUESTIONS) {
                    return amount;
                }
                System.out.println("Invalid questions amount. Amount must be between " + MIN_QUESTIONS + " and " + MAX_QUESTIONS);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer from " + MIN_QUESTIONS + " to " + MAX_QUESTIONS + ".");
            }
        }
    }

    private boolean askQuestion(Scanner scanner, Question question) {
        System.out.println(question.getQuestionText());
        for (Answer answer : question.getAnswers()) {
            System.out.println(answer);
        }

        String inputAnswer = "";
        boolean isAnswerValid = false;
        while (!isAnswerValid) {
            System.out.print("Enter your answer (A | B | C): ");
            inputAnswer = scanner.nextLine().trim();
            if (validateInput(inputAnswer)) {
                isAnswerValid = true;
            } else {
                System.out.println("Invalid answer. Please enter A, B or C.");
            }
        }

        char inputChar = Character.toUpperCase(inputAnswer.charAt(0));
        Answer correctAnswer = findCorrectAnswer(question.getAnswers());
        boolean isUserRight = correctAnswer != null && correctAnswer.getChoiceLabel() == inputChar;

        if (isUserRight) {
            System.out.println("Correct!");
        } else {
            System.out.println("Incorrect! The correct answer was: " + correctAnswer);
        }
        return isUserRight;
    }

    private Answer findCorrectAnswer(Answer[] answers) {
        for (Answer answer : answers) {
            if (answer.isCorrect()) {
                return answer;
            }
        }
        return null;
    }

    private void printSummary(int correctAnswers, int incorrectAnswers, double percentageScore) {
        System.out.println("\n~~~ Game Summary ~~~");
        System.out.println("Correct answers: " + correctAnswers);
        System.out.println("Incorrect answers: " + incorrectAnswers);
        System.out.println(getFeedBackMessage(percentageScore));
    }

    private String formatCategoryName(String category) {
        if (category == null || category.isEmpty()) {
            return "";
        }
        return category.substring(0, 1).toUpperCase() + category.substring(1);
    }

    public boolean validateInput(String input) {
        return input != null && (input.equalsIgnoreCase("a") || input.equalsIgnoreCase("b") || input.equalsIgnoreCase("c"));
    }

    public double calculateScore(int correctAnswers, int totalQuestions) {
        return (1.0 * correctAnswers / totalQuestions) * 100;
    }

    public String getFeedBackMessage(double score) {
        String formattedScore = String.format("%.2f%%", score);
        if (score <= 33.0) {
            return "Score: " + formattedScore + " - " + BAD_RESULT;
        } else if (score <= 66.0) {
            return "Score: " + formattedScore + " - " + REGULAR_RESULT;
        } else if (score < 100.0) {
            return "Score: " + formattedScore + " - " + GOOD_RESULT;
        } else {
            return "Score: " + formattedScore + " - " + PERFECT_RESULT;
        }
    }

    public ArrayList<GameRecord> getGameRecords() {
        return this.gameRecords;
    }

    public boolean askYesOrNo(Scanner scanner, String question) {
        while (true) {
            System.out.print(question + " ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("y")) {
                return true;
            } else if (input.equalsIgnoreCase("no") || input.equalsIgnoreCase("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter Yes or No.");
            }
        }
    }

    public void askUsername(Scanner scanner) {
        while (true) {
            System.out.print("What's your username? ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                this.username = input;
                return;
            }
        }
    }

    public void askCategory(Scanner scanner) {
        while (true) {
            System.out.print("Which category of animals you want to be asked about? (Dogs | Cats | Birds) ");
            String category = scanner.nextLine().trim();
            if (category.equalsIgnoreCase("Dogs")) {
                this.questionsCategory = "Dogs";
                return;
            } else if (category.equalsIgnoreCase("Cats")) {
                this.questionsCategory = "Cats";
                return;
            } else if (category.equalsIgnoreCase("Birds")) {
                this.questionsCategory = "Birds";
                return;
            } else {
                System.out.println("Invalid category. Try again.");
            }
        }
    }
}