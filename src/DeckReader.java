import java.io.IOException;

public interface DeckReader {
    Deck loadDeck(String filePath) throws IOException;
    void saveDeck(Deck deck, String filePath) throws IOException;
}
