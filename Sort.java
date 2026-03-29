@SuppressWarnings("rawtypes")
public abstract class Sort {
    // Counter for critical operations (comparisons)
    protected long operationCount = 0;

    /**
     * Compares two Comparable items
     * @param v first item
     * @param w second item
     * @return true if v < w, false otherwise
     */
    @SuppressWarnings("unchecked")
    protected static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }

    /**
     * Exchanges two elements in an array
     * @param a the array
     * @param i index of first element
     * @param j index of second element
     */
    protected static void exch(Comparable[] a, int i, int j) {
        Comparable t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    /**
     * Prints the array on a single line
     * @param a the array to print
     */
    public static void show(Comparable[] a) {
        for (Comparable item : a) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    /**
     * Tests whether the array entries are in sorted order
     * @param a the array to test
     * @return true if sorted, false otherwise
     */
    public static boolean isSorted(Comparable[] a) {
        for (int i = 1; i < a.length; i++) {
            if (less(a[i], a[i - 1])) {
                return false;
            }
        }
        return true;
    }

    /**
     * Sorts the array - to be implemented by subclasses
     * @param a the array to be sorted
     */
    public abstract void sort(Comparable[] a);

    /**
     * Resets the operation counter
     */
    public void resetOperationCounter() {
        operationCount = 0;
    }
    
    /**
     * Gets the current operation count
     * @return number of critical operations performed
     */
    public long getOperationCount() {
        return operationCount;
    }
    
    /**
     * Increments the operation counter
     */
    protected void incrementOperationCounter() {
        operationCount++;
    }
}