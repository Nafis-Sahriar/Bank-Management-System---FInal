package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/*
 * Utility class for file handling
 * All methods are static → no need to create object
 */
public class FileUtil {

    /*
     * Method 1: Write a single line to file (append mode)
     */
    public static void writeLine(String filePath, String data) {
        try {
            // FileWriter with 'true' means append (don't overwrite)
            FileWriter fw = new FileWriter(filePath, true);

            // BufferedWriter improves performance
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(data);     // write data
            bw.newLine();       // move to next line

            bw.close();         // always close

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    /*
     * Method 2: Read all lines from file
     */
    public static List<String> readAll(String filePath) {

        List<String> lines = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));

            String line;

            // read line by line
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return lines;
    }

    /*
     * Method 3: Overwrite file (used when updating data)
     */
    public static void overwrite(String filePath, List<String> dataList) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));

            for (String data : dataList) {
                bw.write(data);
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error overwriting file: " + e.getMessage());
        }
    }
}