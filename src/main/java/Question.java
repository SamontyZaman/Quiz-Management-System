public class Question {
    String question;
    String[] options;
    int answerKey;

    public Question(String question, String[] options, int answerKey) {
        this.question = question;
        this.options = options;
        this.answerKey = answerKey;
    }
}
