import java.util.List;

public class KMP {

    private final KMPSearcher searcher = new KMPSearcher();

    // Simple wrapper class to expose the search functionality
    public List<Integer> findAll(String text, String pattern) {
        return searcher.search(text, pattern);
    }
}
