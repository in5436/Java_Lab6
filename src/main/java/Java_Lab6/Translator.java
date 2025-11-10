package Java_Lab6;

import java.util.HashMap;
import java.util.Map;

public class Translator {

    private Map<String, String> dictionary;

    public Translator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String english, String ukrainian) {
        this.dictionary.put(english.toLowerCase(), ukrainian);
    }

    public String translate(String englishPhrase) {

        String[] words = englishPhrase.toLowerCase().split(" ");

        StringBuilder translatedPhrase = new StringBuilder();

        for (String word : words) {

            String translation = this.dictionary.getOrDefault(word, word);

            translatedPhrase.append(translation);
            translatedPhrase.append(" ");
        }

        return translatedPhrase.toString().trim();
    }
}
