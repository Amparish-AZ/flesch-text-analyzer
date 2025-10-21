package com.textanalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            demo();
            return;
        }

        String mode = args[0];
        String text = null;

        if ("--text".equals(mode) && args.length >= 2) {
            text = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        } else if ("--file".equals(mode) && args.length == 2) {
            text = readFile(args[1]);
        } else {
            System.err.println("Usage:\n  java com.textanalyzer.Main --text \"Your text here\"\n  java com.textanalyzer.Main --file path/to/file.txt");
            System.exit(1);
        }

        Document d1 = new BasicDocument(text);
        Document d2 = new EfficientDocument(text);

        System.out.println("== BasicDocument ==");
        d1.debugPrint();
        System.out.println("\n== EfficientDocument ==");
        d2.debugPrint();
    }

    private static String readFile(String path) throws IOException {
        return Files.readString(Path.of(path));
    }

    private static void demo() {
        String sample = "This is a test. How many sentences are here? Maybe three! Or four";
        Document d = new BasicDocument(sample);
        d.debugPrint();
        System.out.println("\nTip: run with --text or --file arguments (see README).");
    }
}
