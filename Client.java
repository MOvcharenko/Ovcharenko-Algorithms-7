/**
 * Sorting Algorithm Performance Testing Client
 * @author Akinwale Feranmi Philip
 * Course: SDT 202 Design and Analysis of Data Structures and Algorithms
 * Due Date: 31st of March
 * Time Spent: 5 hours
 * Description: Measures both execution time AND operation counts (comparisons)
 * for four sorting algorithms. Runs multiple trials and averages results.
 * Generates separate CSV files for time and operations data.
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
     * Main method to run comprehensive analysis
     */
    public static void main(String[] args) {
        System.out.println("========================================================================");
        System.out.println("      COMPREHENSIVE SORTING ALGORITHM ANALYSIS");
        System.out.println("       (Time Measurement + Operation Counting)");
        System.out.println("========================================================================");
        System.out.println();
 
        // Warm up the JVM
        warmupJVM();
        
        // Run correctness tests
        runCorrectnessTests();
        
        // Run comprehensive analysis (time + operations)
        runComprehensiveAnalysis();
        
        System.out.println("\n========================================================================");
        System.out.println("           ALL TESTS COMPLETED");
        System.out.println("========================================================================");
    }
 
    /**
     * Warms up JVM
     */
    private static void warmupJVM() {
        System.out.println("Warming up JVM...");
        for (int i = 0; i < 10; i++) {
            Integer[] arr = generateRandomArray(10000);
            
            new Merge().sort(Arrays.copyOf(arr, arr.length));
            new MergeBU().sort(Arrays.copyOf(arr, arr.length));
            new Heap().sort(Arrays.copyOf(arr, arr.length));
            new Quick().sort(Arrays.copyOf(arr, arr.length));
        }
        System.out.println("Warmup complete.\n");
    }
    
    /**
     * Runs basic correctness tests
     */
    private static void runCorrectnessTests() {
        System.out.println("CORRECTNESS TESTS");
        System.out.println("------------------------------------------------------------------------");
        
        Integer[] test = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        
        // Test each algorithm
        String[] algorithms = {"Merge", "MergeBU", "Heap", "Quick"};
        for (String algo : algorithms) {
            Integer[] arr = Arrays.copyOf(test, test.length);
            Sort sorter = createSorter(algo);
            
            System.out.println("Test: " + algo + " Sort");
            System.out.print("Before: ");
            printArray(arr, 9);
            
            sorter.sort(arr);
            
            System.out.print("After:  ");
            printArray(arr, 9);
            System.out.println("Sorted: " + Sort.isSorted(arr));
            System.out.println("Comparisons: " + sorter.getOperationCount());
            System.out.println();
        }
    }
    
    /**
     * Runs comprehensive analysis with both timing and operation counting
     */
    private static void runComprehensiveAnalysis() {
        System.out.println("COMPREHENSIVE PERFORMANCE ANALYSIS (" + NUM_TRIALS + " trials)");
        System.out.println("========================================================================");
        
        // Array sizes from 1000 to 100000
        int[] sizes = {
            1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000,
            15000, 20000, 25000, 30000, 35000, 40000, 45000, 50000,
            60000, 70000, 80000, 90000, 100000
        };
        
        // Storage for results
        long[][] timeResults = new long[4][sizes.length];  // [algorithm][size]
        long[][] opResults = new long[4][sizes.length];    // [algorithm][size]
        
        String[] algorithms = {"Merge", "MergeBU", "Heap", "Quick"};
        
        // Run analysis for each size
        for (int sizeIdx = 0; sizeIdx < sizes.length; sizeIdx++) {
            int size = sizes[sizeIdx];
            
            System.out.println("\n========================================================================");
            System.out.println("Array Size: " + size + " elements");
            System.out.println("========================================================================");
            
            // Arrays to store trial results for this size
            long[][] trialTimes = new long[4][NUM_TRIALS];
            long[][] trialOps = new long[4][NUM_TRIALS];
            
            // Run trials
            for (int trial = 0; trial < NUM_TRIALS; trial++) {
                // Generate random array for this trial
                Integer[] original = generateRandomArray(size);
                
                System.out.println("\n--- Trial " + (trial + 1) + " ---");
                System.out.printf("%-12s %-15s %-20s%n", "Algorithm", "Time (ms)", "Comparisons");
                System.out.println("------------------------------------------------------------------------");
                
                // Test each algorithm
                for (int algoIdx = 0; algoIdx < algorithms.length; algoIdx++) {
                    Integer[] arr = Arrays.copyOf(original, original.length);
                    Sort sorter = createSorter(algorithms[algoIdx]);
                    
                    // Measure time
                    long startTime = System.currentTimeMillis();
                    sorter.sort(arr);
                    long endTime = System.currentTimeMillis();
                    long time = endTime - startTime;
                    
                    // Get operation count
                    long operations = sorter.getOperationCount();
                    sorter.resetOperationCounter();
                    
                    // Verify sorted
                    if (!Sort.isSorted(arr)) {
                        System.out.println("ERROR: " + algorithms[algoIdx] + " did not sort correctly!");
                        return;
                    }
                    
                    // Store results
                    trialTimes[algoIdx][trial] = time;
                    trialOps[algoIdx][trial] = operations;
                    
                    System.out.printf("%-12s %-15d %-20d%n", 
                                     algorithms[algoIdx], time, operations);
                }
            }
            
            // Calculate and display averages for this size
            System.out.println("\n========================================================================");
            System.out.println("AVERAGES for N = " + size);
            System.out.println("========================================================================");
            System.out.printf("%-12s %-15s %-20s %-18s%n", 
                             "Algorithm", "Avg Time (ms)", "Avg Comparisons", "Ops/Element");
            System.out.println("------------------------------------------------------------------------");
            
            for (int algoIdx = 0; algoIdx < algorithms.length; algoIdx++) {
                long avgTime = calculateAverage(trialTimes[algoIdx]);
                long avgOps = calculateAverage(trialOps[algoIdx]);
                double opsPerElement = (double) avgOps / size;
                
                timeResults[algoIdx][sizeIdx] = avgTime;
                opResults[algoIdx][sizeIdx] = avgOps;
                
                System.out.printf("%-12s %-15d %-20d %-18.2f%n", 
                                 algorithms[algoIdx], avgTime, avgOps, opsPerElement);
            }
        }
        
        // Generate CSV files
        generateTimeCSV(sizes, timeResults);
        generateOperationsCSV(sizes, opResults);
        generateCombinedReport(sizes, timeResults, opResults);
    }
    
    /**
     * Creates a sorter instance for the given algorithm
     */
    private static Sort createSorter(String algorithm) {
        switch (algorithm) {
            case "Merge": return new Merge();
            case "MergeBU": return new MergeBU();
            case "Heap": return new Heap();
            case "Quick": return new Quick();
            default: throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        }
    }
    
    /**
     * Generates CSV file with timing data
     */
    private static void generateTimeCSV(int[] sizes, long[][] timeResults) {
        try {
            FileWriter writer = new FileWriter("sorting_time.csv");
            writer.write("Size,Merge,MergeBU,Heap,Quick\n");
            
            for (int i = 0; i < sizes.length; i++) {
                writer.write(sizes[i] + "," + 
                           timeResults[0][i] + "," + 
                           timeResults[1][i] + "," + 
                           timeResults[2][i] + "," + 
                           timeResults[3][i] + "\n");
            }
            
            writer.close();
            System.out.println("\n✓ Generated: sorting_time.csv");
        } catch (IOException e) {
            System.out.println("Error writing time CSV: " + e.getMessage());
        }
    }
    
    /**
     * Generates CSV file with operation count data
     */
    private static void generateOperationsCSV(int[] sizes, long[][] opResults) {
        try {
            FileWriter writer = new FileWriter("sorting_operations.csv");
            writer.write("Size,Merge,MergeBU,Heap,Quick\n");
            
            for (int i = 0; i < sizes.length; i++) {
                writer.write(sizes[i] + "," + 
                           opResults[0][i] + "," + 
                           opResults[1][i] + "," + 
                           opResults[2][i] + "," + 
                           opResults[3][i] + "\n");
            }
            
            writer.close();
            System.out.println("✓ Generated: sorting_operations.csv");
        } catch (IOException e) {
            System.out.println("Error writing operations CSV: " + e.getMessage());
        }
    }
    
    /**
     * Generates combined analysis report
     */
    private static void generateCombinedReport(int[] sizes, long[][] timeResults, long[][] opResults) {
        try {
            FileWriter writer = new FileWriter("sorting_analysis_report.txt");
            
            writer.write("====================================================================\n");
            writer.write("   COMPREHENSIVE SORTING ALGORITHM ANALYSIS REPORT\n");
            writer.write("====================================================================\n\n");
            
            writer.write("Analysis performed with " + NUM_TRIALS + " trials per array size\n");
            writer.write("Array sizes tested: " + sizes.length + " different sizes from " + 
                        sizes[0] + " to " + sizes[sizes.length-1] + " elements\n\n");
            
            writer.write("CRITICAL OPERATIONS COUNTED:\n");
            writer.write("  - Merge/MergeBU: Comparisons during merge\n");
            writer.write("  - Heap: Comparisons during sink operations\n");
            writer.write("  - Quick: Comparisons during partition\n\n");
            
            writer.write("====================================================================\n");
            writer.write("DETAILED RESULTS\n");
            writer.write("====================================================================\n\n");
            
            String[] algorithms = {"Merge", "MergeBU", "Heap", "Quick"};
            
            for (int i = 0; i < sizes.length; i++) {
                writer.write(String.format("N = %d elements\n", sizes[i]));
                writer.write("--------------------------------------------------------------------\n");
                writer.write(String.format("%-12s %-15s %-20s %-15s%n", 
                           "Algorithm", "Time (ms)", "Comparisons", "Comp/Element"));
                writer.write("--------------------------------------------------------------------\n");
                
                for (int algoIdx = 0; algoIdx < 4; algoIdx++) {
                    double compPerElement = (double) opResults[algoIdx][i] / sizes[i];
                    writer.write(String.format("%-12s %-15d %-20d %-15.2f%n",
                               algorithms[algoIdx], 
                               timeResults[algoIdx][i],
                               opResults[algoIdx][i],
                               compPerElement));
                }
                writer.write("\n");
            }
            
            // Growth analysis
            writer.write("====================================================================\n");
            writer.write("GROWTH RATE ANALYSIS (comparing first and last array sizes)\n");
            writer.write("====================================================================\n\n");
            
            int firstIdx = 0;
            int lastIdx = sizes.length - 1;
            double sizeRatio = (double) sizes[lastIdx] / sizes[firstIdx];
            
            writer.write(String.format("Size increased from %d to %d (%.1fx increase)\n\n", 
                       sizes[firstIdx], sizes[lastIdx], sizeRatio));
            
            writer.write(String.format("%-12s %-20s %-25s%n", 
                       "Algorithm", "Operations Ratio", "Expected for O(n log n)"));
            writer.write("--------------------------------------------------------------------\n");
            
            double expectedRatio = sizeRatio * (Math.log(sizes[lastIdx]) / Math.log(sizes[firstIdx]));
            
            for (int algoIdx = 0; algoIdx < 4; algoIdx++) {
                double opRatio = (double) opResults[algoIdx][lastIdx] / opResults[algoIdx][firstIdx];
                writer.write(String.format("%-12s %-20.2f %-25.2f%n",
                           algorithms[algoIdx], opRatio, expectedRatio));
            }
            
            writer.write("\nNote: All four algorithms should show approximately O(n log n) growth\n");
            writer.write("Quick sort may vary due to randomization\n");
            
            writer.close();
            System.out.println("✓ Generated: sorting_analysis_report.txt");
            
        } catch (IOException e) {
            System.out.println("Error writing analysis report: " + e.getMessage());
        }
    }
    
    /**
     * Calculates average of an array
     */
    private static long calculateAverage(long[] values) {
        long sum = 0;
        for (long value : values) {
            sum += value;
        }
        return sum / values.length;
    }
    
    /**
     * Generates random array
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
     * Prints array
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