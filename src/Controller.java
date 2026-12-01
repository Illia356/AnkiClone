public class Controller {
    private final Deck deck;
    private final Visuals visuals;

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

    public void initialize() {
        visuals.setDemoMenuAction(e -> visuals.showStudyScreen());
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
