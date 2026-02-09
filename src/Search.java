import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {
    public void searchInFile(String filePath, String keyword) throws IOException {
        String lowerKeyword = keyword.toLowerCase();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String header = reader.readLine(); // Read/Skip header
            System.out.println("\n--- Search Results for: " + keyword + " ---");
            System.out.println("Project Name | Category | Funding Amount");
            System.out.println("----------------------------------------");

            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                // Check if the line contains the keyword (case-insensitive)
                if (line.toLowerCase().contains(lowerKeyword)) {
                    count++;
                    // Assuming standard CSV format; might need a proper CSV parser for complex fields
                    String[] columns = line.split(",");
                    
                    // Basic error checking to ensure columns exist
                    if (columns.length >= 3) {
                        String name = columns[1];    
                        String category = columns[2]; 
                        String amount = columns[0];   
                        
                        
                        System.out.printf("%s | %s | %s%n", name, category, amount);
                    }
                }
            }
            System.out.println("Count of matches: " + count);
        }
        catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }

    }
}
