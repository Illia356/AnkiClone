import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionListener;

public class Visuals {
    private JFrame frame;

    private CardLayout cardLayout;

    private JPanel mainContainer;
    private JPanel menuPanel;
    private JPanel studyPanel;

    private JPanel centerPanel;
    private JPanel centerPanelMenu;
    private JPanel bottomPanel;

    private JButton showAnswerButton;
    private JButton nextCardButton;
    private JButton previousCardButton;

    private JButton loadFromFileButton;
    private JButton loadFromDatabaseButton;

    private JButton[] ratingButtons = new JButton[5];

    private JLabel word;
    private JLabel pronunciation;
    private JLabel translation;
    private JLabel romaji;

    private JLabel menuText;

    private final JMenuBar menuBar = new JMenuBar();
    private final JMenu fileMenu = new JMenu("File");
    private final JMenuItem aboutItem = new JMenuItem("About");
    private final JMenuItem mainMenuItem = new JMenuItem("Go Back");
    private final JMenuItem exitItem = new JMenuItem("Exit");

    public Visuals( ) {
        createWindow();
        setVisuals();
    }

    private void createWindow() {
        frame = new JFrame("Anki!");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout(10,20);
        mainContainer = new JPanel(cardLayout);

        initMainMenu();
        initStudy();

        mainContainer.add(menuPanel, "MENU");
        mainContainer.add(studyPanel, "STUDY");

        frame.add(mainContainer);
        frame.setVisible(true);
    }

    private void initMainMenu() {
        menuPanel = new JPanel(new BorderLayout(10 ,20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 20, 20));

        setMainMenu();
    }

    private void initStudy() {
        studyPanel = new JPanel(new BorderLayout(10 ,20));
        studyPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initLabels();
        initButtons();
        initMenuPanel();
    }

    private void setMainMenu() {
        centerPanelMenu = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        loadFromFileButton = new JButton("Load cards from the file");
        loadFromDatabaseButton = new JButton("Load from the Database");

        centerPanelMenu.add(loadFromFileButton);
        centerPanelMenu.add(loadFromDatabaseButton);
        menuPanel.add(centerPanelMenu, BorderLayout.CENTER);
    }

    private void initLabels() {
        centerPanel = new JPanel(new GridLayout(4,1,5,5));

        word = new JLabel("", SwingConstants.CENTER);
        pronunciation = new JLabel("", SwingConstants.CENTER);
        translation = new JLabel("", SwingConstants.CENTER);
        romaji = new JLabel("", SwingConstants.CENTER);

        centerPanel.add(word);
        centerPanel.add(pronunciation);
        centerPanel.add(romaji);
        centerPanel.add(translation);

        studyPanel.add(centerPanel, BorderLayout.CENTER);
    }

    private void initButtons() {
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        showAnswerButton= new JButton("Show Answer");
        nextCardButton = new JButton("Next card");
        previousCardButton = new JButton("Previous card");

        for (int i = 0; i < ratingButtons.length; i++) {
            ratingButtons[i] = new JButton(String.valueOf(i + 1));
            ratingButtons[i].setVisible(false); //too lazy to do it now
            bottomPanel.add(ratingButtons[i]);
        }

        bottomPanel.add(showAnswerButton);
        bottomPanel.add(nextCardButton);
        bottomPanel.add(previousCardButton);

        studyPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setVisuals() {
        word.setFont(new Font("SansSerif", Font.BOLD, 36));
        pronunciation.setFont(new Font("SansSerif", Font.PLAIN, 20));
        romaji.setFont(new Font("SansSerif", Font.PLAIN, 20));
        translation.setFont(new Font("SansSerif", Font.PLAIN, 20));
    }

    public void updateVisuals(Flashcard card) {
        word.setText(card.getWord());

        pronunciation.setText(card.getReading());

        romaji.setText(card.getRomaji());

        translation.setText("");
    }

    public void showStudyScreen() {
        mainMenuItem.setVisible(true);
        cardLayout.show(mainContainer, "STUDY");
    }

    public void showMenuScreen() {
        mainMenuItem.setVisible(false);
        cardLayout.show(mainContainer, "MENU");
    }

    public void setDemoMenuAction(ActionListener action) { loadFromFileButton.addActionListener(action); }

    public void setNextAction(ActionListener action) {
        nextCardButton.addActionListener(action);
    }

    public void setPreviousAction(ActionListener action) { previousCardButton.addActionListener(action); }

    public void setShowAnswerButton(ActionListener action)  { showAnswerButton.addActionListener(action); }

    private void initMenuPanel() {
        mainMenuItem.setVisible(false);

        fileMenu.add(aboutItem);
        fileMenu.add(mainMenuItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);
    }

    public void showInformationMessage(String message) {
        JOptionPane.showMessageDialog(
                frame,
                message,
                "Information",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(
                frame,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public void showTranslation(String text) {
        translation.setText(text);
        showAnswerButton.setText("Hide");
    }

    public void hideTranslation() {
        translation.setText("");
        showAnswerButton.setText("Show Answer");
    }

    public String chooseCsvFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose CSV file");
        chooser.setFileFilter(new FileNameExtensionFilter("CSV file(*.csv)", "csv"));

        int result = chooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().getAbsolutePath();
        }
        return null;
    }

    public JMenuItem getAboutItem() { return aboutItem; }

    public JMenuItem getMainMenuItem() { return mainMenuItem; }

    public JMenuItem getExitItem() { return exitItem; }

    public JLabel getWord() {
        return word;
    }

    public JLabel getPronunciation() {
        return pronunciation;
    }

    public JLabel getTranslation() {
        return translation;
    }

    public JLabel getRomaji() {
        return romaji;
    }
}
