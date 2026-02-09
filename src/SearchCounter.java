import java.util.HashMap;
import java.util.Map;


// the "Search Memory"
public class SearchCounter {
    // SearchCounter has a dictionary that contains the search keywords as keys and the number of times they have been searched as the values. 
    // It is incremented each time a search is performed.
    private Map<String, Integer> searchCounts;

    public SearchCounter() {
        this.searchCounts = new HashMap<>();
    }

    public void incrementSearchCount(String keyword) {
        // Increment the count for the given keyword
        // If the keyword is not present, it will be added with a count of 1
        searchCounts.put(keyword, searchCounts.getOrDefault(keyword, 0) + 1);
    }

    public int getSearchCount(String keyword) {
        // Return the count for the given keyword
        // Returns 0 if the keyword has not been searched
        return searchCounts.getOrDefault(keyword, 0);
    }

    public void displayAllCounts() {
        System.out.println("\n--- Search Counts ---");
        if (searchCounts.isEmpty()) {
            System.out.println("No searches performed yet.");
        } else {
            for (Map.Entry<String, Integer> entry : searchCounts.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}
