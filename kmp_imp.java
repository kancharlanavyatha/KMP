import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class test {
    
    // Method to convert file contents to String
    public static String fileToString(String filePath) throws IOException
     { 
        Path path = Paths.get(filePath); 
        return Files.readString(path).replaceAll("\\s+", " ").toLowerCase();       
            
        }
        public static int[] buildLPS(String pattern) {
            int[] lps = new int[pattern.length()];
            int j = 0, i = 1;
    
            while (i < pattern.length()) {
                if (pattern.charAt(i) == pattern.charAt(j)) {
                    lps[i++] = ++j;
                } else if (j > 0) {
                    j = lps[j - 1];
                } else {
                    lps[i++] = 0;
                }
            }
            return lps;
        }
        public static int KMPSearch(String pattern, String text) {
            int[] lps = buildLPS(pattern);
            int i = 0, j = 0;
            int matchedChars = 0;
    
            while (i < text.length()) {
                if (pattern.charAt(j) == text.charAt(i)) {
                    i++; j++;
                    if (j == pattern.length()) {
                        matchedChars += j;  // Count full match
                        j = lps[j - 1];     // Continue checking for other matches
                    }
                } else if (j > 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
            return matchedChars;
        }
        
    
  
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Original File: ");
        String x = sc.nextLine();
        System.out.println("Enter the Plagiarised File: ");
        String y = sc.nextLine();
        
        
        try {
            String pat1 = fileToString(x);
            String pat2 = fileToString(y);

            int matched = KMPSearch(pat1, pat2);
            double per = (((double) matched)/(pat1.length()))*100.0;

            System.out.println("Plagerism Percentage: "+per+"%");

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}