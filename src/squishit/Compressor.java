package squishit;

public class Compressor {

    private static final int MAX_COUNT = 1000000;

    public static String compress(String text) {
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < text.length()) {
            char current = text.charAt(i);
            int count = countRun(text, i);

            if (current == '\n' || current == '\r') {
                for (int j = 0; j < count; j++) {
                    result.append(current);
                }

                i = i + count;
                continue;
            }

            result.append(count);

            if (Character.isDigit(current) || current == '\\') {
                result.append('\\');
            }

            result.append(current);

            i = i + count;
        }

        return result.toString();
    }

    public static String decompress(String compressedText) {
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < compressedText.length()) {

            char first = compressedText.charAt(i);

            if (first == '\n' || first == '\r') {
                result.append(first);
                i++;
                continue;
            }

            if (!Character.isDigit(compressedText.charAt(i))) {
                throw new IllegalArgumentException("Missing character count");
            }

            int count = 0;

            while (i < compressedText.length()
                    && Character.isDigit(compressedText.charAt(i))) {

                count = count * 10
                        + (compressedText.charAt(i) - '0');

                if (count > MAX_COUNT) {
                    throw new IllegalArgumentException("Character count is too large");
                }

                i++;
            }

            if (count <= 0) {
                throw new IllegalArgumentException("Invalid character count");
            }

            if (i >= compressedText.length()) {
                throw new IllegalArgumentException("Incomplete compressed text");
            }

            char current = compressedText.charAt(i);
            i++;

            if (current == '\\') {

                if (i >= compressedText.length()) {
                    throw new IllegalArgumentException("Incomplete escape sequence");
                }

                current = compressedText.charAt(i);
                i++;

                if (!Character.isDigit(current) && current != '\\') {
                    throw new IllegalArgumentException("Invalid escape sequence");
                }
            }

            for (int j = 0; j < count; j++) {
                result.append(current);
            }
        }

        return result.toString();
    }

    private static int countRun(String text, int start) {
        char current = text.charAt(start);
        int count = 1;

        while (start + count < text.length()
                && text.charAt(start + count) == current) {
            count++;
        }

        return count;
    }

    public static double calculateSavings(int originalSize, int compressedSize) {
        if (originalSize == 0) {
            return 0;
        }

        return (1.0 - (double) compressedSize / originalSize) * 100;
    }

    public static int getSize(String text) {
        return text.getBytes(java.nio.charset.StandardCharsets.UTF_8).length;
    }

    public static boolean isCorrect(String original, String restored) {
        return original.equals(restored);
    }
}