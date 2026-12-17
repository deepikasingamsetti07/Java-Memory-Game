package memorygame;

public class QuizCard extends Card {
    private String content;
    private String pairValue;
    private boolean question;

    public QuizCard(String content, String pairValue, boolean question) {
        super();
        this.content = content;
        this.pairValue = pairValue;
        this.question = question;
    }

    public String getContent() {
        return content;
    }

    public boolean matches(QuizCard other) {
        return this.pairValue.equals(other.content);
    }
}