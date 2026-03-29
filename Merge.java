@SuppressWarnings("rawtypes")
public class Merge extends Sort {
    
    private static Comparable[] aux;  // Auxiliary array for merges
    
    /**
     * Sorts the array using top-down merge sort
     * @param a the array to be sorted
     */
    @Override
    public void sort(Comparable[] a) {
        aux = new Comparable[a.length];  // Allocate space just once
        sort(a, 0, a.length - 1);
    }
    
    /**
     * Recursive sort method - sorts a[lo..hi]
     * @param a the array to sort
     * @param lo the lower bound (inclusive)
     * @param hi the upper bound (inclusive)
     */
    private void sort(Comparable[] a, int lo, int hi) {
        // Sort a[lo..hi]
        if (hi <= lo) return;
        
        int mid = lo + (hi - lo) / 2;
        
        sort(a, lo, mid);        // Sort left half
        sort(a, mid + 1, hi);    // Sort right half
        merge(a, lo, mid, hi);   // Merge results
    }
    
    /**
     * Merges two sorted subarrays a[lo..mid] and a[mid+1..hi]
     * @param a the array containing the subarrays
     * @param lo the start of the first subarray
     * @param mid the end of the first subarray
     * @param hi the end of the second subarray
     */
    private void merge(Comparable[] a, int lo, int mid, int hi) {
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
            //DOMINANT OPERATION
            else if (less(aux[j], aux[i])) {
                // Right element is smaller
                a[k] = aux[j++];
                incrementOperationCounter();
            }
            else {
                // Left element is smaller or equal
                a[k] = aux[i++];
            }
        }
    }
}