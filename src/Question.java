public class Question {
    private String questionText;
    private String category;
    private Answer[] answers;

    public Question(String questionText, String category, Answer[] answers) {
        this.questionText = questionText;
        this.category = category;
        this.answers = answers;
    }

    public String getQuestionText() {
        return this.questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Answer[] getAnswers() {
        return this.answers;
    }

    public void setAnswers(Answer[] answers) {
        this.answers = answers;
    }
}