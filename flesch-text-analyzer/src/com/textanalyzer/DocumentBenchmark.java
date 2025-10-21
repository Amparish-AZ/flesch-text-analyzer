package com.textanalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Simple benchmark comparing Basic vs Efficient on a large text file. */
public class DocumentBenchmark {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java com.textanalyzer.DocumentBenchmark path/to/large.txt");
            System.exit(1);
        }
        String text = Files.readString(Path.of(args[0]));

        long t1 = System.currentTimeMillis();
        Document b = new BasicDocument(text);
        double s1 = b.getFleschScore();
        long t2 = System.currentTimeMillis();

        long t3 = System.currentTimeMillis();
        Document e = new EfficientDocument(text);
        double s2 = e.getFleschScore();
        long t4 = System.currentTimeMillis();

        System.out.printf("BasicDocument:  score=%.3f  time=%d ms%n", s1, (t2 - t1));
        System.out.printf("EfficientDocument: score=%.3f  time=%d ms%n", s2, (t4 - t3));
    }
}
