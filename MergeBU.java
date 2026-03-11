
public class MergeBU {
    
    private static Comparable[] aux;  // Auxiliary array for merges
    
    /**
     * Sorts the array using bottom-up merge sort
     * @param a the array to be sorted
     */
    public static void sort(Comparable[] a) {
        // Do lg N passes of pairwise merges
        int N = a.length;
        aux = new Comparable[N];
        
        for (int sz = 1; sz < N; sz = sz + sz) {  // sz: subarray size
            for (int lo = 0; lo < N - sz; lo += sz + sz) {  // lo: subarray index
                merge(a, lo, lo + sz - 1, Math.min(lo + sz + sz - 1, N - 1));
            }
        }
    }
    
    /**
     * Merges two sorted subarrays a[lo..mid] and a[mid+1..hi]
     * @param a the array containing the subarrays
     * @param lo the start of the first subarray
     * @param mid the end of the first subarray
     * @param hi the end of the second subarray
     */
    private static void merge(Comparable[] a, int lo, int mid, int hi) {
        // Merge a[lo..mid] with a[mid+1..hi]
        int i = lo;
        int j = mid + 1;
        
        // Copy a[lo..hi] to aux[lo..hi]
        for (int k = lo; k <= hi; k++) {
            aux[k] = a[k];
        }
        
        // Merge back to a[lo..hi]
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                // Left half exhausted, take from right
                a[k] = aux[j++];
            }
            else if (j > hi) {
                // Right half exhausted, take from left
                a[k] = aux[i++];
            }
            else if (less(aux[j], aux[i])) {
                // Right element is smaller
                a[k] = aux[j++];
            }
            else {
                // Left element is smaller or equal
                a[k] = aux[i++];
            }
        }
    }
    
    /**
     * Compares two Comparable items
     * @param v first item
     * @param w second item
     * @return true if v < w, false otherwise
     */
    private static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }
    
    /**
     * Exchanges two elements in an array
     * @param a the array
     * @param i index of first element
     * @param j index of second element
     */
    private static void exch(Comparable[] a, int i, int j) {
        Comparable t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    /**
     * Prints the array on a single line
     * @param a the array to print
     */
    public static void show(Comparable[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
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
}