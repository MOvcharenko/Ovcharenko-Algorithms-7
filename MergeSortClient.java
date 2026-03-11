/**
 * Merge Sort Performance Testing Client
 * @author Akinwale Feranmi Philip
 * Course: SDT 202 Design and Analysis of Data Structures and Algorithms
 * Due Date: 18th of March
 * Time Spent: 4 hours
 * Description: Client program to measure and compare the running time of
 * top-down and bottom-up merge sort implementations for different input sizes.
 * Generates data for plotting performance comparison graphs.
 * AI Tools: No AI code generation tools were used
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class MergeSortClient {
    
    /**
     * Main method to run performance tests
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("========================================================================");
        System.out.println("           MERGE SORT PERFORMANCE COMPARISON");
        System.out.println("========================================================================");
        System.out.println();

        //Warm up the JVM
        warmupJVM();
        
        // Run basic correctness tests first
        runCorrectnessTests();
        
        // Run performance comparison
        runPerformanceTests();
        
        // Generate CSV data for plotting
        generateCSVData();
        
        System.out.println("\n========================================================================");
        System.out.println("           ALL TESTS COMPLETED");
        System.out.println("========================================================================");
    }

    /**
     * Warms up Java Virtual Machine by running sorts on small arrays first
     */
    private static void warmupJVM() {
        System.out.println("Warming up JVM...");
        for (int i = 0; i < 10; i++) {
            Integer[] arr1 = generateRandomArray(10000);
            Integer[] arr2 = Arrays.copyOf(arr1, arr1.length);
            Merge.sort(arr1);
            MergeBU.sort(arr2);
        }
        System.out.println("Warmup complete.\n");
    }
    
    /**
     * Runs basic correctness tests on both implementations
     */
    private static void runCorrectnessTests() {
        System.out.println("CORRECTNESS TESTS");
        System.out.println("------------------------------------------------------------------------");
        
        // Test 1: Small array - Top-down
        Integer[] arr1 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 1: Top-down Merge Sort (small array)");
        System.out.print("Before: ");
        printArray(arr1, 9);
        Merge.sort(arr1);
        System.out.print("After:  ");
        printArray(arr1, 9);
        System.out.println("Sorted: " + Merge.isSorted(arr1));
        System.out.println();
        
        // Test 2: Small array - Bottom-up
        Integer[] arr2 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 2: Bottom-up Merge Sort (small array)");
        System.out.print("Before: ");
        printArray(arr2, 9);
        MergeBU.sort(arr2);
        System.out.print("After:  ");
        printArray(arr2, 9);
        System.out.println("Sorted: " + MergeBU.isSorted(arr2));
        System.out.println();
        
        // Test 3: String array - Top-down
        String[] arr3 = {"merge", "sort", "algorithm", "top", "down", "recursive"};
        System.out.println("Test 3: Top-down with Strings");
        System.out.print("Before: ");
        printArray(arr3, 6);
        Merge.sort(arr3);
        System.out.print("After:  ");
        printArray(arr3, 6);
        System.out.println("Sorted: " + Merge.isSorted(arr3));
        System.out.println();
        
        // Test 4: String array - Bottom-up
        String[] arr4 = {"merge", "sort", "algorithm", "bottom", "up", "iterative"};
        System.out.println("Test 4: Bottom-up with Strings");
        System.out.print("Before: ");
        printArray(arr4, 6);
        MergeBU.sort(arr4);
        System.out.print("After:  ");
        printArray(arr4, 6);
        System.out.println("Sorted: " + MergeBU.isSorted(arr4));
        System.out.println();
    }
    
    /**
     * Runs performance comparison tests
     */
    private static void runPerformanceTests() {
        System.out.println("PERFORMANCE COMPARISON");
        System.out.println("------------------------------------------------------------------------");
        
        // Test sizes from 10k to 1000k (1 million)
        int[] sizes = {10000, 50000, 100000, 250000, 500000, 750000, 1000000};
        
        System.out.printf("%-15s %-20s %-20s %-15s%n", 
                         "Size", "Top-down (ms)", "Bottom-up (ms)", "Difference");
        System.out.println("------------------------------------------------------------------------");
        
        for (int size : sizes) {
            // Generate random array
            Integer[] original = generateRandomArray(size);
            
            // Test top-down merge sort
            Integer[] arr1 = Arrays.copyOf(original, original.length);
            long topDownTime = measureTime(arr1, true);
            boolean topDownSorted = Merge.isSorted(arr1);
            
            // Test bottom-up merge sort
            Integer[] arr2 = Arrays.copyOf(original, original.length);
            long bottomUpTime = measureTime(arr2, false);
            boolean bottomUpSorted = MergeBU.isSorted(arr2);
            
            // Verify both are sorted
            if (!topDownSorted || !bottomUpSorted) {
                System.out.println("ERROR: Array not sorted correctly!");
                return;
            }
            
            // Calculate difference
            long difference = topDownTime - bottomUpTime;
            String diffStr = (difference > 0 ? "+" : "") + difference;
            
            System.out.printf("%-15d %-20d %-20d %-15s%n", 
                             size, topDownTime, bottomUpTime, diffStr);
        }
        
        System.out.println();
        System.out.println("Note: Positive difference means bottom-up is faster.");
        System.out.println("      Negative difference means top-down is faster.");
        System.out.println();
    }
    
    /**
     * Generates CSV data for plotting
     */
    private static void generateCSVData() {
        System.out.println("GENERATING CSV DATA FOR PLOTTING");
        System.out.println("------------------------------------------------------------------------");
        
        // More granular size range for better plot
        int[] sizes = {10000, 25000, 50000, 75000, 100000, 150000, 200000, 
                      250000, 300000, 400000, 500000, 600000, 700000, 
                      800000, 900000, 1000000};
        
        try {
            FileWriter writer = new FileWriter("mergesort_performance.csv");
            writer.write("Size,TopDown,BottomUp\n");
            
            System.out.println("Processing array sizes...");
            
            for (int size : sizes) {
                // Generate random array
                Integer[] original = generateRandomArray(size);
                
                // Test top-down
                Integer[] arr1 = Arrays.copyOf(original, original.length);
                long topDownTime = measureTime(arr1, true);
                
                // Test bottom-up
                Integer[] arr2 = Arrays.copyOf(original, original.length);
                long bottomUpTime = measureTime(arr2, false);
                
                writer.write(size + "," + topDownTime + "," + bottomUpTime + "\n");
                System.out.println("  Completed size: " + size);
            }
            
            writer.close();
            System.out.println("\nCSV file generated: mergesort_performance.csv");
            System.out.println("You can plot this data using Excel, Python, or R.");
            
        } catch (IOException e) {
            System.out.println("Error writing CSV file: " + e.getMessage());
        }
    }
    
    /**
     * Measures the execution time of a sorting algorithm
     * @param arr the array to sort
     * @param useTopDown true for top-down, false for bottom-up
     * @return execution time in milliseconds
     */
    private static long measureTime(Integer[] arr, boolean useTopDown) {
        long startTime = System.currentTimeMillis();
        
        if (useTopDown) {
            Merge.sort(arr);
        } else {
            MergeBU.sort(arr);
        }
        
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }
    
    /**
     * Generates a random array of integers
     * @param size the size of the array
     * @return array of random integers
     */
    private static Integer[] generateRandomArray(int size) {
        Integer[] arr = new Integer[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000000);
        }
        return arr;
    }
    
    /**
     * Prints an array (or first n elements if array is large)
     * @param arr the array to print
     * @param maxElements maximum elements to print
     */
    private static void printArray(Comparable[] arr, int maxElements) {
        int limit = Math.min(arr.length, maxElements);
        for (int i = 0; i < limit; i++) {
            System.out.print(arr[i] + " ");
        }
        if (arr.length > maxElements) {
            System.out.print("...");
        }
        System.out.println();
    }
}