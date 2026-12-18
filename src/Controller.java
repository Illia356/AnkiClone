import java.io.IOException;

public class Controller {
    private Deck deck;
    private final Visuals visuals;
    private final CsvDeckLoader deckLoader = new CsvDeckLoader();

    private boolean answerVisible = false;

    public Controller(Deck deck, Visuals visuals) {
        this.deck = deck;
        this.visuals = visuals;
    }

    private void nextCard() {
        deck.nextCard();

        answerVisible = false;
        visuals.hideTranslation();

        visuals.updateVisuals(deck.getCurrentIndex());
    }

    private void previousCard() {
        deck.previousCard();

        answerVisible = false;
        visuals.hideTranslation();

        visuals.updateVisuals(deck.getCurrentIndex());
    }

    private void toggleAnswer() {
        if (!answerVisible) {
            answerVisible = true;
            visuals.showTranslation(deck.getCurrentIndex().getTranslation());
        } else {
            answerVisible = false;
            visuals.hideTranslation();
        }
    }

    public void readFromCsv(String filePath) {
        try {
            this.deck = deckLoader.loadDeck(filePath);
        } catch (IOException e) {
            visuals.showErrorMessage("Cannot read this file");
        }
    }

    public void saveToCv(String filepath) {
        try {
            deckLoader.saveDeck(deck, filepath);
        } catch (IOException e) {
            visuals.showErrorMessage("Deck cannot be saved to the file");
        }
    }

    private void setDeckLoader() {
        String filePath = visuals.chooseCsvFile();

        if (filePath != null) {
            readFromCsv(filePath);
            visuals.showStudyScreen();
            visuals.updateVisuals(deck.getCurrentIndex());
        }
    }

    public void initialize() {
        visuals.setDemoMenuAction(e -> setDeckLoader());
        visuals.setNextAction(e -> nextCard());
        visuals.setPreviousAction(e -> previousCard());
        visuals.setShowAnswerButton(e -> toggleAnswer());
        menuButtonsInit();
    }

    private void menuButtonsInit() {
        visuals.getAboutItem().addActionListener(e -> visuals.showInformationMessage("Mini Anki clone! Build 20.11.2026"));
        visuals.getMainMenuItem().addActionListener(e -> visuals.showMenuScreen());
        visuals.getExitItem().addActionListener(e -> System.exit(1));
    }
}
