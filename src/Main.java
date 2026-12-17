public class Main {
    static Visuals visuals = new Visuals();
    static Deck deck = new Deck();
    static Controller controller = new Controller(deck, visuals);

    public static void main(String[] args) {
        controller.initialize();
    }
}