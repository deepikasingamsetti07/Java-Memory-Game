
package memorygame;

public class SymbolCard extends Card {

    private String imagePath;
    private String matchKey;

    public SymbolCard(String imagePath) {
        super();
        this.imagePath = imagePath;

        // Remove the number and extension to get the matching key
        this.matchKey = imagePath.replaceAll("[0-9]+\\.png$", "");
    }

    public String getImagePath() {
        return imagePath;
    }

    public boolean matches(SymbolCard other) {
        return this.matchKey.equals(other.matchKey);
    }
}
