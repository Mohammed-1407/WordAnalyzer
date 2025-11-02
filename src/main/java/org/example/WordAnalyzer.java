package org.example;

public class WordAnalyzer {
    private final String word;

    public WordAnalyzer(String aWord) {
        if (aWord == null) throw new IllegalArgumentException("word must not be null");
        word = aWord;
    }

    public char firstRepeatedCharacter() {
        for (int i = 0; i < word.length() - 1; i++) {
            if (word.charAt(i) == word.charAt(i + 1)) {
                return word.charAt(i);
            }
        }
        return '\0'; // sentinel meaning none found
    }

    public int find(char c, int pos) {
        if (pos < 0) pos = 0;
        for (int i = pos; i < word.length(); i++) {
            if (word.charAt(i) == c) return i;
        }
        return -1;
    }

    public char firstMultipleCharacter() {
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            // use find(c, i+1) to look for another occurrence
            if (find(c, i + 1) != -1) {
                return c;
            }
        }
        return '\0';
    }

    public int countRepeatedCharacters() {
        if (word.length() < 2) return 0;
        int count = 0;
        int i = 0;
        while (i < word.length() - 1) {
            if (word.charAt(i) == word.charAt(i + 1)) {
                // found the start of a repeated block; skip whole block
                count++;
                char repeatedChar = word.charAt(i);
                // advance i until char changes
                while (i < word.length() && word.charAt(i) == repeatedChar) {
                    i++;
                }
            } else {
                i++;
            }
        }
        return count;
    }
}
