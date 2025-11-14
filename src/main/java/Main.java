import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Running three test cases: short, medium, and long examples
        runExampleShort();
        runExampleMedium();
        runExampleLong();
    }

    private static void runExampleShort() {
        // Short string example to demonstrate basic functionality
        String text = "ababcabcabababd";
        String pattern = "ababd";

        runBenchmark("Short example", text, pattern);
    }

    private static void runExampleMedium() {
        // Medium-length string that contains repeated phrases
        String text = "Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet.";
        String pattern = "Lorem ipsum";

        runBenchmark("Medium example", text, pattern);
    }

    private static void runExampleLong() {
        // Generating a long test string by repeating a pattern many times
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 2000; i++) {
            sb.append("ababcababa");
        }

        String text = sb.toString();
        String pattern = "ababa";

        runBenchmark("Long example", text, pattern);
    }

    private static void runBenchmark(String title, String text, String pattern) {

        // Creating an instance of the KMP algorithm class
        KMP kmp = new KMP();

        // Measuring execution time for the pattern search
        long startTime = System.nanoTime();
        List<Integer> found = kmp.findAll(text, pattern);
        long endTime = System.nanoTime();

        long durationNs = endTime - startTime;          // Duration in nanoseconds
        double durationMs = durationNs / 1_000_000.0;   // Converted to milliseconds

        // Printing benchmark information
        System.out.println(title);
        System.out.println("Text length: " + text.length());
        System.out.println("Pattern length: " + pattern.length());
        System.out.println("Found occurrences: " + found.size());

        // If the list of positions is small, print all of them; otherwise print only first 10
        if (found.size() <= 20) {
            System.out.println("Positions: " + found);
        } else {
            System.out.println("First 10 positions: " + found.subList(0, 10));
        }

        // Printing execution time
        System.out.println("Time (ns): " + durationNs);
        System.out.println("Time (ms): " + durationMs);
        System.out.println();
    }
}
