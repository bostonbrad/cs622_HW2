import java.io.*;
import java.util.List; 

public class MergeDirectoryFiles {

    public String inputDirectory = "./data/raw/";
    public String outputFile = "./data/merged/merged_output.csv";


    // create instance of directory
    File dir = new File(inputDirectory);
    
    // Get list of all the files in form of String Array
    String[] fileNames = dir.list();
    
    
    
    public void mergeFiles(List<String> inputPaths, String outputPath) throws IOException {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
        // Flag first file to handle header row
        boolean isFirstFile = true;

        for (String path : inputPaths) {
            String fullPath = inputDirectory + path;
            try (BufferedReader reader = new BufferedReader(new FileReader(fullPath))) {
                String line;
                boolean isHeaderLine = true;

                while ((line = reader.readLine()) != null) {
                    // If it's the header line AND not the first file, skip it
                    if (isHeaderLine && !isFirstFile) {
                        isHeaderLine = false;
                        continue;
                    }
                    
                    writer.write(line);
                    writer.newLine();
                    isHeaderLine = false; // After the first line, we are in the data
                }
            }
            isFirstFile = false; // Subsequent files will now skip their headers
        }
    }

    
}

}