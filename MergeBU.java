
@SuppressWarnings("rawtypes")
public class MergeBU extends Sort {
    
    private static Comparable[] aux;  // Auxiliary array for merges
    
    /**
     * Sorts the array using bottom-up merge sort
     * @param a the array to be sorted
     */
    @Override
    public void sort(Comparable[] a) {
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
            // DOMINANT OPERATION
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