
package squishit;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static String lastOriginal = "";
    private static String lastCompressed = "";
    private static boolean hasLastResult = false;

    private static int compressionCount = 0;
    private static int decompressionCount = 0;
    private static int filesProcessed = 0;

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       SQUISHIT TEXT COMPRESSOR");
        System.out.println("====================================");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("============== MENU ==============");
            System.out.println("1. Compress text");
            System.out.println("2. Decompress text");
            System.out.println("3. Show compression report");
            System.out.println("4. Compress a file");
            System.out.println("5. Decompress a file");
            System.out.println("6. Compression challenge");
            System.out.println("7. Show statistics");
            System.out.println("8. Run tests");
            System.out.println("0. Exit");
            System.out.println("==================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    compressText();
                    break;

                case "2":
                    decompressText();
                    break;

                case "3":
                    showReport();
                    break;

                case "4":
                    compressFile();
                    break;

                case "5":
                    decompressFile();
                    break;

                case "6":
                    compressionChallenge();
                    break;

                case "7":
                    showStatistics();
                    break;

                case "8":
                    TestRunner.runTests();
                    break;

                case "0":
                    running = false;
                    System.out.println("Thank you for using SQUISHIT!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void compressText() {
        System.out.print("Enter text: ");
        String original = scanner.nextLine();

        String compressed = Compressor.compress(original);

        lastOriginal = original;
        lastCompressed = compressed;
        hasLastResult = true;

        compressionCount++;

        System.out.println();
        System.out.println("Compressed text:");
        System.out.println(compressed);

        askToContinueWithResult();
    }

    private static void decompressText() {
        System.out.print("Enter compressed text: ");
        String compressed = scanner.nextLine();

        try {
            String restored = Compressor.decompress(compressed);

            System.out.println();
            System.out.println("Restored text:");
            System.out.println(restored);

            decompressionCount++;

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please check your compressed text and try again.");
        }
    }

    private static void askToContinueWithResult() {
        System.out.print("Would you like to see the compression report? (yes/no): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            showReport();
        }
    }

    private static void showReport() {
        if (!hasLastResult) {
            System.out.println("No compression result available yet.");
            return;
        }

        int originalSize = Compressor.getSize(lastOriginal);
        int compressedSize = Compressor.getSize(lastCompressed);

        double savings = Compressor.calculateSavings(
                originalSize, compressedSize
        );

        System.out.println();
        System.out.println("========== COMPRESSION REPORT ==========");
        System.out.println("Original size: " + originalSize + " bytes");
        System.out.println("Compressed size: " + compressedSize + " bytes");
        System.out.printf("Space saved: %.2f%%%n", savings);

        if (savings < 0) {
            System.out.println("Warning: Compression increased the file size.");
        }

        System.out.println("========================================");
    }

    private static void compressFile() {
        try {
            System.out.print("Enter input file path: ");
            String inputPath = scanner.nextLine();

            String original = FileManager.readFile(inputPath);

            if (original.isEmpty()) {
                System.out.println("The input file is empty.");
                return;
            }

            String compressed = Compressor.compress(original);

            System.out.print("Enter output file path: ");
            String outputPath = scanner.nextLine();

            FileManager.writeFile(outputPath, compressed);

            lastOriginal = original;
            lastCompressed = compressed;
            hasLastResult = true;

            compressionCount++;
            filesProcessed++;

            int originalSize = Compressor.getSize(original);
            int compressedSize = Compressor.getSize(compressed);

            double savings = Compressor.calculateSavings(
                    originalSize, compressedSize
            );

            createStatsReport(
                    inputPath,
                    outputPath,
                    originalSize,
                    compressedSize,
                    savings
            );

            System.out.println("File compressed successfully!");
            System.out.println("Saved to: " + outputPath);
            System.out.println("Report saved to: stats_output.txt");

            askToContinueWithResult();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    private static void createStatsReport(
            String inputPath,
            String outputPath,
            int originalSize,
            int compressedSize,
            double savings) throws IOException {

        String status = "Compression successful";

        if (savings < 0) {
            status = "Compression successful, but file size increased";
        }

        String report = "";

        report += "========== SQUISHIT REPORT ==========\n\n";
        report += "Input file: " + inputPath + "\n";
        report += "Output file: " + outputPath + "\n\n";
        report += "Original size: " + originalSize + " bytes\n";
        report += "Compressed size: " + compressedSize + " bytes\n";
        report += String.format("Space saved: %.2f%%%n", savings);
        report += "\nStatus: " + status + "\n";
        report += "=====================================\n";

        if (savings < 0) {
            report += "Warning: Compression increased the file size.\n";
        }

        FileManager.writeFile("stats_output.txt", report);
    }

    private static void decompressFile() {
        try {
            System.out.print("Enter compressed file path: ");
            String inputPath = scanner.nextLine();

            String compressed = FileManager.readFile(inputPath);

            String restored = Compressor.decompress(compressed);

            System.out.print("Enter output file path: ");
            String outputPath = scanner.nextLine();

            FileManager.writeFile(outputPath, restored);

            decompressionCount++;
            filesProcessed++;

            System.out.println("File decompressed successfully!");
            System.out.println("Restored file saved to: " + outputPath);

        } catch (IOException | RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please check the file and try again.");
        }
    }

    private static void compressionChallenge() {
        String text = "AminaAAAAA loves Javaaa!!!";

        System.out.println();
        System.out.println("========== COMPRESSION CHALLENGE ==========");
        System.out.println("Original text: " + text);

        String compressed = Compressor.compress(text);

        System.out.println("Compressed text: " + compressed);
        System.out.println("===========================================");
    }

    private static void showStatistics() {
        System.out.println();
        System.out.println("========== STATISTICS ==========");
        System.out.println("Text and file compressions: " + compressionCount);
        System.out.println("Decompressions: " + decompressionCount);
        System.out.println("Files processed: " + filesProcessed);
        System.out.println("================================");
    }
}
