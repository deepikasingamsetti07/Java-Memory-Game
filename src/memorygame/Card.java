package memorygame;

public class Card {
    private boolean revealed;
    private boolean matched;

    public Card() {
        revealed = false;
        matched = false;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }
}