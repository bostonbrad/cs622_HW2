import java.io.*;
import java.util.Arrays;
import java.util.Scanner;


public class Main {

    public static void searchKeyword(String searchKeyword, String outputFile, SearchCounter counter) {
       

        try {
            Search searcher = new Search();
            searcher.searchInFile(outputFile, searchKeyword);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try {
            
            int countForSearchTerm;
            counter.incrementSearchCount(searchKeyword);
            countForSearchTerm = counter.getSearchCount(searchKeyword);
            
            if (countForSearchTerm > 1) {
                System.out.println("Count for search term: " + countForSearchTerm);
            } else {
                System.out.println("First search for term: " + searchKeyword);
                
            }
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void mergeFiles(String inputDirectory, String outputFile, File dir) {
                // Get list of all the files in form of String Array
        String[] fileNames = dir.list();

        if (fileNames == null || fileNames.length == 0) {
            System.out.println("No files found in " + inputDirectory);
            return;
        }
        System.out.println("Files found in " + inputDirectory);
        for (String fileName : fileNames) {
            System.out.println(fileName);
        }

        try {
            MergeDirectoryFiles merger = new MergeDirectoryFiles();
            merger.mergeFiles(Arrays.asList(fileNames), outputFile);
            System.out.println("Files merged successfully into " + outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
       
        String inputDirectory = "./data/raw/";
        String outputFile = "./data/merged/merged_output.csv";
        SearchCounter counter = new SearchCounter();
        boolean running = true;
        Scanner scanner = new Scanner(System.in);


        // create instance of directory
        File dir = new File(inputDirectory);

        // mergeFiles(inputDirectory, outputFile, dir);

        System.out.println("Welcome to the Kickstarter Data Search Tool");

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Merge Kickstarter Files");
            System.out.println("2. Search for a Keyword");
            System.out.println("3. View Search history");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    mergeFiles(inputDirectory, outputFile, dir);
                    break;

                case "2":
                    System.out.print("Enter keyword to search: ");
                    String keyword = scanner.nextLine();
                    // Record in history and perform search
                    searchKeyword(keyword, outputFile, counter);
                    break;

                case "3":
                    counter.displayAllCounts();
                    break;

                case "4":
                    System.out.println("Exiting program. Goodbye!");
                    running = false; // This breaks the while loop
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();

        // // Get list of all the files in form of String Array
        // String[] fileNames = dir.list();

        // if (fileNames == null || fileNames.length == 0) {
        //     System.out.println("No files found in " + inputDirectory);
        //     return;
        // }
        // System.out.println("Files found in " + inputDirectory);
        // for (String fileName : fileNames) {
        //     System.out.println(fileName);
        // }

        // try {
        //     MergeDirectoryFiles merger = new MergeDirectoryFiles();
        //     merger.mergeFiles(Arrays.asList(fileNames), outputFile);
        //     System.out.println("Files merged successfully into " + outputFile);
        // } catch (IOException e) {
        //     e.printStackTrace();
        // }
        // Search the output file for the keyword:
        // searchKeyword("challenges", outputFile, counter);
        // searchKeyword("robot", outputFile, counter);
        // searchKeyword("challenges", outputFile, counter);
        // searchKeyword("challenges", outputFile, counter);
        // searchKeyword("challenges", outputFile, counter);
        // searchKeyword("fitness", outputFile, counter);
        // searchKeyword("wearable", outputFile, counter);
        
    }
}