import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CsvDeckLoader implements DeckReader {

    @Override
    public Deck loadDeck(String filePath) {
        Deck deck = new Deck();
        Path path = Paths.get(filePath);

        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] lines = line.split(";", 4);

                String word = lines[0];
                String reading = lines[1];
                String romaji = lines[2];
                String translation = lines[3];
                deck.add(new Flashcard(word, reading, romaji, translation));
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot read this file");
        }

        return deck;
    }

    @Override
    public void saveDeck(Deck deck, String filepath) {
        Path path = Paths.get(filepath);

        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Flashcard card : deck.getCards()) {
                String line = card.getWord() + ";" + card.getReading() + ";"
                        + card.getRomaji() + ";" + card.getTranslation();

                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Couldnt write to the file");
        }
    }
}
