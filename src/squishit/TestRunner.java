package squishit;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class TestRunner {

    public static boolean runTests() {
        File inputFolder = new File("tests/input");
        File outputFolder = new File("tests/output");

        if (!inputFolder.exists() || !outputFolder.exists()) {
            System.out.println("Test folders were not found.");
            return false;
        }

        File[] inputFiles = inputFolder.listFiles();

        if (inputFiles == null) {
            System.out.println("Could not read test files.");
            return false;
        }

        Arrays.sort(inputFiles);

        int passed = 0;
        int total = 0;

        System.out.println();
        System.out.println("========== SQUISHIT TESTS ==========");

        for (int i = 0; i < inputFiles.length; i++) {
            File inputFile = inputFiles[i];

            if (!inputFile.isFile()
                    || !inputFile.getName().endsWith(".txt")) {
                continue;
            }

            total++;

            String fileName = inputFile.getName();
            String outputPath = "tests/output/" + fileName;

            try {
                String original = FileManager.readFile(inputFile.getPath());

                if (!FileManager.fileExists(outputPath)) {
                    System.out.println("FAIL: " + fileName + " (output missing)");
                    continue;
                }

                String expected = FileManager.readFile(outputPath);

                String compressed = Compressor.compress(original);
                String restored = Compressor.decompress(compressed);

                boolean compressionCorrect = compressed.equals(expected);
                boolean decompressionCorrect =
                        Compressor.isCorrect(original, restored);

                if (compressionCorrect && decompressionCorrect) {
                    passed++;
                    System.out.println("PASS: " + fileName);
                } else {
                    System.out.println("FAIL: " + fileName);

                    if (!compressionCorrect) {
                        System.out.println("  Compression result is incorrect.");
                    }

                    if (!decompressionCorrect) {
                        System.out.println("  Decompression result is incorrect.");
                    }
                }

            } catch (IOException | RuntimeException e) {
                System.out.println("FAIL: " + fileName);
                System.out.println("  Error: " + e.getMessage());
            }
        }

        System.out.println("------------------------------------");
        System.out.println("Passed: " + passed + " / " + total);

        if (passed == total && total >= 10) {
            System.out.println("ALL TESTS PASSED!");
            return true;
        }

        System.out.println("Some tests need attention.");
        return false;
    }
}
