package Task9;

import java.util.*;

public class SimpleWordDictionary {
    private final Map<Character, TreeSet<String>> wordsMap = new TreeMap<>();

    public SimpleWordDictionary(String[] words) {
        for (String word : words) {
            if (word != null && !word.isEmpty()) {
                char c = Character.toUpperCase(word.charAt(0));
                wordsMap.putIfAbsent(c, new TreeSet<>());
                wordsMap.get(c).add(word);
            }
        }
    }

    public void printAll() {
        for (var e : wordsMap.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }

    public void printWordsOfLetter(char letter) {
        char c = Character.toUpperCase(letter);
        var set = wordsMap.get(c);
        if (set != null && !set.isEmpty()) {
            System.out.println(c + ": " + set);
        } else {
            System.out.println("No words found for letter: " + c);
        }
    }
}
