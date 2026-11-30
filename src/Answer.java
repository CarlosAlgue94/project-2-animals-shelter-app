public class Answer {
    private char choiceLabel;
    private String optionText;
    private boolean isCorrect;

    public Answer(char choiceLabel, String optionText, boolean isCorrect) {
        this.choiceLabel = Character.toUpperCase(choiceLabel);
        this.optionText = optionText;
        this.isCorrect = isCorrect;
    }

    public char getChoiceLabel() {
        return this.choiceLabel;
    }

    public void setChoiceLabel(char choiceLabel) {
        this.choiceLabel = choiceLabel;
    }

    public String getOptionText() {
        return this.optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public boolean isCorrect() {
        return this.isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }

    @Override
    public String toString() {
        return choiceLabel + ": " + optionText;
    }
}