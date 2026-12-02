/* 
 * Created by: MFROB
 * Created on: Dec 2026
 * This program uses a recursive binary search to find the
 * first occurrence of a number in a sorted array.
 * It reads from input.txt and writes the results to output.txt.
 */

import java.io.File;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class RecBinSearch {

    // Returns the index of the first searchNum, or -1 if not found
    public static int recBinSearch(int[] arrayOfNum, int searchNum, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = (low + high) / 2;

        if (arrayOfNum[mid] == searchNum) {
            if (mid > 0 && arrayOfNum[mid - 1] == searchNum) {
                return recBinSearch(arrayOfNum, searchNum, low, mid - 1);
            }
            return mid;
        } else if (arrayOfNum[mid] > searchNum) {
            return recBinSearch(arrayOfNum, searchNum, low, mid - 1);
        } else {
            return recBinSearch(arrayOfNum, searchNum, mid + 1, high);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(new File("input.txt"));
        PrintWriter writer = new PrintWriter("output.txt");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            // skip blank lines
            if (line.equals("")) {
                continue;
            }

            // split on any amount of whitespace (spaces or tabs)
            String[] parts = line.split("\\s+");

            // first number is the search number, the rest is the array
            int searchNum = Integer.parseInt(parts[0]);
            int[] arrayOfNum = new int[parts.length - 1];
            for (int i = 1; i < parts.length; i++) {
                arrayOfNum[i - 1] = Integer.parseInt(parts[i]);
            }

            Arrays.sort(arrayOfNum);
            writer.println(recBinSearch(arrayOfNum, searchNum, 0, arrayOfNum.length - 1));
        }

        scanner.close();
        writer.close();
    }
}