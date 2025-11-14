import java.util.ArrayList;
import java.util.List;

public class KMPSearcher {

    private final LPSBuilder lpsBuilder = new LPSBuilder();

    // Performs KMP search and returns all starting indices of matches
    public List<Integer> search(String text, String pattern) {

        List<Integer> result = new ArrayList<>();

        // Basic validation for empty or null input
        if (text == null || pattern == null || pattern.isEmpty()) {
            return result;
        }

        int[] lps = lpsBuilder.build(pattern);
        int i = 0; // index in text
        int j = 0; // index in pattern

        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                // full match found
                if (j == pattern.length()) {
                    result.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                // mismatch after j > 0
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    // mismatch at start
                    i++;
                }
            }
        }

        return result;
    }
}
