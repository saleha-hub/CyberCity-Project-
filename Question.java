public class Question {

    public String prompt;
    public String[] options;
    public int correct;

    public Question(String prompt, String[] options, int correct) {
        this.prompt = prompt;
        this.options = options;
        this.correct = correct;
    }
}
