
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String username;
    private LocalDateTime dateTime;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String username, int correctAnswers, int incorrectAnswers) {
        this.username = username;
        this.dateTime = LocalDateTime.now();
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getDateTime() {
        return this.dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getCorrectAnswers() {
        return this.correctAnswers;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public int getIncorrectAnswers() {
        return this.incorrectAnswers;
    }

    public void setIncorrectAnswers(int incorrectAnswers) {
        this.incorrectAnswers = incorrectAnswers;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(formatter);
        return  "username: " + this.username + " | " +
                "dateTime: " + formattedDateTime + " | " +
                "correctAnswers: " + correctAnswers + " | " +
                "incorrectAnswers: " + incorrectAnswers;
    }
}