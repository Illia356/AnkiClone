public interface DeckReader {
    Deck loadDeck(String filePath);
    void saveDeck(Deck deck, String filePath);
}
