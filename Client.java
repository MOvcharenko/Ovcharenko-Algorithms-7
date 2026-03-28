/**
 * Sorting Algorithm Performance Testing Client
 * @author Akinwale Feranmi Philip
 * Course: SDT 202 Design and Analysis of Data Structures and Algorithms
 * Due Date: 31st of March
 * Time Spent: 5 hours
 * Description: Client program to measure and compare the running time of
 * four sorting implementations: Merge (top-down), MergeBU (bottom-up), 
 * Heap, and Quick for different input sizes. Runs multiple trials and 
 * averages results. Generates data for plotting performance comparison graphs.
 * AI Tools: No AI code generation tools were used
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class Client {
    
    // Number of trials for averaging
    private static final int NUM_TRIALS = 5;
    
    /**
     * Main method to run performance tests
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("========================================================================");
        System.out.println("           SORTING ALGORITHM PERFORMANCE COMPARISON");
        System.out.println("========================================================================");
        System.out.println();

        // Warm up the JVM
        warmupJVM();
        
        // Run basic correctness tests first
        runCorrectnessTests();
        
        // Run performance comparison and generate CSV data in one pass
        runPerformanceTestsAndGenerateCSV();
        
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
            Integer[] arr3 = Arrays.copyOf(arr1, arr1.length);
            Integer[] arr4 = Arrays.copyOf(arr1, arr1.length);
            
            new Merge().sort(arr1);
            new MergeBU().sort(arr2);
            new Heap().sort(arr3);
            new Quick().sort(arr4);
        }
        System.out.println("Warmup complete.\n");
    }
    
    /**
     * Runs basic correctness tests on all implementations
     */
    private static void runCorrectnessTests() {
        System.out.println("CORRECTNESS TESTS");
        System.out.println("------------------------------------------------------------------------");
        
        // Test 1: Small array - Merge (Top-down)
        Integer[] arr1 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 1: Merge Sort (Top-down) - small array");
        System.out.print("Before: ");
        printArray(arr1, 9);
        new Merge().sort(arr1);
        System.out.print("After:  ");
        printArray(arr1, 9);
        System.out.println("Sorted: " + Merge.isSorted(arr1));
        System.out.println();
        
        // Test 2: Small array - MergeBU (Bottom-up)
        Integer[] arr2 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 2: Merge Sort (Bottom-up) - small array");
        System.out.print("Before: ");
        printArray(arr2, 9);
        new MergeBU().sort(arr2);
        System.out.print("After:  ");
        printArray(arr2, 9);
        System.out.println("Sorted: " + MergeBU.isSorted(arr2));
        System.out.println();
        
        // Test 3: Small array - Heap
        Integer[] arr3 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 3: Heap Sort - small array");
        System.out.print("Before: ");
        printArray(arr3, 9);
        new Heap().sort(arr3);
        System.out.print("After:  ");
        printArray(arr3, 9);
        System.out.println("Sorted: " + Heap.isSorted(arr3));
        System.out.println();
        
        // Test 4: Small array - Quick
        Integer[] arr4 = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Test 4: Quick Sort - small array");
        System.out.print("Before: ");
        printArray(arr4, 9);
        new Quick().sort(arr4);
        System.out.print("After:  ");
        printArray(arr4, 9);
        System.out.println("Sorted: " + Quick.isSorted(arr4));
        System.out.println();
        
        // Test 5: String array - Merge
        String[] arr5 = {"merge", "sort", "algorithm", "top", "down", "recursive"};
        System.out.println("Test 5: Merge Sort with Strings");
        System.out.print("Before: ");
        printArray(arr5, 6);
        new Merge().sort(arr5);
        System.out.print("After:  ");
        printArray(arr5, 6);
        System.out.println("Sorted: " + Merge.isSorted(arr5));
        System.out.println();
        
        // Test 6: String array - Heap
        String[] arr6 = {"heap", "sort", "algorithm", "binary", "tree", "structure"};
        System.out.println("Test 6: Heap Sort with Strings");
        System.out.print("Before: ");
        printArray(arr6, 6);
        new Heap().sort(arr6);
        System.out.print("After:  ");
        printArray(arr6, 6);
        System.out.println("Sorted: " + Heap.isSorted(arr6));
        System.out.println();
    }
    
    /**
     * Runs performance comparison tests and generates CSV data in single pass
     */
    private static void runPerformanceTestsAndGenerateCSV() {
        System.out.println("PERFORMANCE COMPARISON (" + NUM_TRIALS + " trials with averaging)");
        System.out.println("========================================================================");
        
        // Array sizes from 1000 to 100000 with smooth granularity
        int[] sizes = {
            1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000,
            15000, 20000, 25000, 30000, 35000, 40000, 45000, 50000,
            60000, 70000, 80000, 90000, 100000
        };
        
        // Store all results for CSV generation
        long[][] mergeResults = new long[sizes.length][NUM_TRIALS];
        long[][] mergeBUResults = new long[sizes.length][NUM_TRIALS];
        long[][] heapResults = new long[sizes.length][NUM_TRIALS];
        long[][] quickResults = new long[sizes.length][NUM_TRIALS];
        
        // Run trials for each size
        for (int sizeIdx = 0; sizeIdx < sizes.length; sizeIdx++) {
            int size = sizes[sizeIdx];
            
            System.out.println("\n------------------------------------------------------------------------");
            System.out.println("Array Size: " + size + " elements");
            System.out.println("------------------------------------------------------------------------");
            System.out.printf("%-10s %-15s %-15s %-15s %-15s%n", 
                             "Trial", "Merge (ms)", "MergeBU (ms)", "Heap (ms)", "Quick (ms)");
            System.out.println("------------------------------------------------------------------------");
            
            for (int trial = 0; trial < NUM_TRIALS; trial++) {
                // Generate random array for this trial
                Integer[] original = generateRandomArray(size);
                
                // Test Merge (Top-down)
                Integer[] arr1 = Arrays.copyOf(original, original.length);
                long mergeTime = measureTime(arr1, "Merge");
                mergeResults[sizeIdx][trial] = mergeTime;
                
                // Test MergeBU (Bottom-up)
                Integer[] arr2 = Arrays.copyOf(original, original.length);
                long mergeBUTime = measureTime(arr2, "MergeBU");
                mergeBUResults[sizeIdx][trial] = mergeBUTime;
                
                // Test Heap
                Integer[] arr3 = Arrays.copyOf(original, original.length);
                long heapTime = measureTime(arr3, "Heap");
                heapResults[sizeIdx][trial] = heapTime;
                
                // Test Quick
                Integer[] arr4 = Arrays.copyOf(original, original.length);
                long quickTime = measureTime(arr4, "Quick");
                quickResults[sizeIdx][trial] = quickTime;
                
                // Verify all are sorted
                if (!Merge.isSorted(arr1) || !MergeBU.isSorted(arr2) || 
                    !Heap.isSorted(arr3) || !Quick.isSorted(arr4)) {
                    System.out.println("ERROR: Array not sorted correctly!");
                    return;
                }
                
                // Print trial results
                System.out.printf("%-10d %-15d %-15d %-15d %-15d%n", 
                                 trial + 1, mergeTime, mergeBUTime, heapTime, quickTime);
            }
            
            // Calculate and print averages for this size
            long mergeAvg = calculateAverage(mergeResults[sizeIdx]);
            long mergeBUAvg = calculateAverage(mergeBUResults[sizeIdx]);
            long heapAvg = calculateAverage(heapResults[sizeIdx]);
            long quickAvg = calculateAverage(quickResults[sizeIdx]);
            
            System.out.println("------------------------------------------------------------------------");
            System.out.printf("%-10s %-15d %-15d %-15d %-15d%n", 
                             "AVERAGE:", mergeAvg, mergeBUAvg, heapAvg, quickAvg);
        }
        
        // Generate CSV file with averages
        generateCSVFromResults(sizes, mergeResults, mergeBUResults, heapResults, quickResults);
    }
    
    /**
     * Generates CSV file from collected results
     * @param sizes array of test sizes
     * @param mergeResults results for Merge sort
     * @param mergeBUResults results for MergeBU sort
     * @param heapResults results for Heap sort
     * @param quickResults results for Quick sort
     */
    private static void generateCSVFromResults(int[] sizes, long[][] mergeResults, 
                                              long[][] mergeBUResults, long[][] heapResults, 
                                              long[][] quickResults) {
        System.out.println("\n========================================================================");
        System.out.println("GENERATING CSV DATA FILE");
        System.out.println("========================================================================");
        
        try {
            FileWriter writer = new FileWriter("sorting_performance.csv");
            writer.write("Size,Merge,MergeBU,Heap,Quick\n");
            
            for (int i = 0; i < sizes.length; i++) {
                long mergeAvg = calculateAverage(mergeResults[i]);
                long mergeBUAvg = calculateAverage(mergeBUResults[i]);
                long heapAvg = calculateAverage(heapResults[i]);
                long quickAvg = calculateAverage(quickResults[i]);
                
                writer.write(sizes[i] + "," + mergeAvg + "," + mergeBUAvg + "," + 
                           heapAvg + "," + quickAvg + "\n");
            }
            
            writer.close();
            System.out.println("CSV file generated: sorting_performance.csv");
            System.out.println("File contains average times from " + NUM_TRIALS + " trials");
            System.out.println("You can plot this data using Excel, Python, or R.");
            
        } catch (IOException e) {
            System.out.println("Error writing CSV file: " + e.getMessage());
        }
    }
    
    /**
     * Calculates the average of an array of longs
     * @param values array of values
     * @return average value
     */
    private static long calculateAverage(long[] values) {
        long sum = 0;
        for (long value : values) {
            sum += value;
        }
        return sum / values.length;
    }
    
    /**
     * Measures the execution time of a sorting algorithm
     * @param arr the array to sort
     * @param algorithm name of algorithm: "Merge", "MergeBU", "Heap", or "Quick"
     * @return execution time in milliseconds
     */
    private static long measureTime(Integer[] arr, String algorithm) {
        long startTime = System.currentTimeMillis();
        
        switch (algorithm) {
            case "Merge":
                new Merge().sort(arr);
                break;
            case "MergeBU":
                new MergeBU().sort(arr);
                break;
            case "Heap":
                new Heap().sort(arr);
                break;
            case "Quick":
                new Quick().sort(arr);
                break;
            default:
                throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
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