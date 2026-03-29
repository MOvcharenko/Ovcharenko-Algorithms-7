@SuppressWarnings("rawtypes")
public class Heap extends Sort {
    @Override
    public void sort(Comparable[] a) {
        int N = a.length;
        
        // Heap construction (heapify)
        // Start from N/2 - 1 because nodes after N/2 are leaves
        for (int k = N/2 - 1; k >= 0; k--)
            sink(a, k, N);
        
        // Sortdown
        while (N > 1) {
            exch(a, 0, --N);  // Move max to end
            sink(a, 0, N);     // Restore heap property
        }
    }
    
    private void sink(Comparable[] a, int k, int N) {
        while (2*k + 1 < N) {
            int j = 2*k + 1;
            
             // DOMINANT OPERATION
            // Find larger child
            if (j < N - 1 && less(a[j], a[j+1])){
                j++;
                incrementOperationCounter();
            } 
            
            // If parent is not less than larger child, heap property satisfied
            if (!less(a[k], a[j])) break;
            
            // Exchange parent with larger child
            exch(a, k, j);
            
            // Move down to child position
            k = j;
        }
    }
}