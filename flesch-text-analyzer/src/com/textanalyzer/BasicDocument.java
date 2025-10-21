package com.textanalyzer;

import java.util.List;

/**
 * A "lazy" implementation: compute counts as needed
 * using regex tokenization directly from the text.
 */
public class BasicDocument extends Document {

    public BasicDocument(String text) {
        super(text);
    }

    @Override
    public int getNumWords() {
        // Words are alphabetic runs
        List<String> words = getTokens("[A-Za-z]+");
        return words.size();
    }

    @Override
    public int getNumSentences() {
        // Sentences are tokenized by end punctuation . ! ?
        // The regex matches sentence-like segments.
        List<String> sentences = getTokens("[^.!?]+");
        // If trailing punctuation is missing, the last token is still a sentence.
        return sentences.size();
    }

    @Override
    public int getNumSyllables() {
        int total = 0;
        for (String word : getTokens("[A-Za-z]+")) {
            total += countSyllables(word);
        }
        return total;
    }
}
