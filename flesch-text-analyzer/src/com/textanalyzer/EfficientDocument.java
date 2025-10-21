package com.textanalyzer;

import java.util.List;

/**
 * An "eager" implementation that precomputes counts at construction.
 */
public class EfficientDocument extends Document {
    private int numWords;
    private int numSentences;
    private int numSyllables;

    public EfficientDocument(String text) {
        super(text);
        computeStats();
    }

    private void computeStats() {
        List<String> sentenceTokens = getTokens("[^.!?]+");
        this.numSentences = sentenceTokens.size();
        List<String> wordTokens = getTokens("[A-Za-z]+");
        this.numWords = wordTokens.size();

        int syll = 0;
        for (String w : wordTokens) {
            syll += countSyllables(w);
        }
        this.numSyllables = syll;
    }

    @Override
    public int getNumWords() { return numWords; }

    @Override
    public int getNumSentences() { return numSentences; }

    @Override
    public int getNumSyllables() { return numSyllables; }
}
