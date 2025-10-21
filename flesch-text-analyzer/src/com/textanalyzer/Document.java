package com.textanalyzer;

import java.util.List;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Abstract document representing text and providing basic utilities.
 * 
 * You typically extend this with either BasicDocument (lazy counting)
 * or EfficientDocument (eager counting).
 */
public abstract class Document {
    private String text;

    protected Document(String text) {
        this.text = text == null ? "" : text;
    }

    /** Return the text of this document */
    public String getText() {
        return this.text;
    }

    /** Return the number of words in the document */
    public abstract int getNumWords();

    /** Return the number of sentences in the document */
    public abstract int getNumSentences();

    /** Return the number of syllables in the document */
    public abstract int getNumSyllables();

    /**
     * Implement the Flesch score calculation:
     *   206.835 - 1.015*(words/sentences) - 84.6*(syllables/words)
     */
    public double getFleschScore() {
        int words = getNumWords();
        int sentences = getNumSentences();
        int syllables = getNumSyllables();

        if (words == 0 || sentences == 0) {
            // Avoid divide-by-zero; define score as 0 for empty/degenerate text.
            return 0.0;
        }

        double wPerS = ((double) words) / sentences;
        double sPerW = ((double) syllables) / words;
        return 206.835 - (1.015 * wPerS) - (84.6 * sPerW);
    }

    /** 
     * Get tokens matching a regex pattern.
     */
    protected List<String> getTokens(String pattern) {
        ArrayList<String> tokens = new ArrayList<>();
        Pattern tokSplitter = Pattern.compile(pattern);
        Matcher m = tokSplitter.matcher(getText());

        while (m.find()) {
            tokens.add(m.group());
        }
        return tokens;
    }

    /**
     * Count syllables in a single word using the conventional rules:
     *  - one or more consecutive vowels (aeiouy) is a syllable
     *  - a trailing 'e' is silent unless it is the only syllable
     *  - minimum 1 syllable
     */
    protected int countSyllables(String word) {
        int count = 0;
        boolean prevIsVowel = false;
        String w = word.toLowerCase();

        for (int i = 0; i < w.length(); i++) {
            char c = w.charAt(i);
            boolean isVowel = isVowel(c);

            if (isVowel && !prevIsVowel) {
                count++;
            }
            prevIsVowel = isVowel;
        }

        // Handle trailing 'e' silent rule
        if (w.endsWith("e") && count > 1 && !isVowelBeforeSilentE(w)) {
            count--;
        }

        if (count == 0) count = 1;
        return count;
    }

    private boolean isVowel(char c) {
        return "aeiouy".indexOf(c) >= 0;
    }

    /**
     * Returns true if the character before the last 'e' is a vowel,
     * used to detect cases like "make" => 'a' before 'e' indicates
     * the last 'e' is likely silent.
     */
    private boolean isVowelBeforeSilentE(String lowerWord) {
        if (!lowerWord.endsWith("e") || lowerWord.length() < 2) return false;
        char before = lowerWord.charAt(lowerWord.length() - 2);
        return isVowel(before);
    }

    /** Quick test helper for debugging (prints counts & score). */
    public void debugPrint() {
        System.out.println("Text: " + getText());
        System.out.println("#Sentences: " + getNumSentences());
        System.out.println("#Words: " + getNumWords());
        System.out.println("#Syllables: " + getNumSyllables());
        System.out.printf("Flesch Score: %.3f%n", getFleschScore());
    }
}
