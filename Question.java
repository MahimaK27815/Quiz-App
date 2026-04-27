public class Question {
    private String questionText;
    private String[] options;
    private int correctAnswer;

    public Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void displayQuestion() {
    System.out.println("\n" + Colors.CYAN + questionText + Colors.RESET);
    for (int i = 0; i < options.length; i++) {
        System.out.println(Colors.YELLOW + (i + 1) + ". " + options[i] + Colors.RESET);
    }
}

    public boolean isCorrect(int answer) {
        return answer == correctAnswer;
    }
}