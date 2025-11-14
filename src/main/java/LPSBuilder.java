public class LPSBuilder {

    // Builds the LPS (Longest Prefix Suffix) array for the pattern
    public int[] build(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];

        int len = 0; // length of previous longest prefix
        int i = 1;   // starts from index 1

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    // fallback to previous prefix value
                    len = lps[len - 1];
                } else {
                    // no prefix found
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
