package asset.heap;

public class HeapSort {
    public static void sort(int[] a, PerformanceTracker t) {
        if (a == null)
            throw new IllegalArgumentException("Array is null");
        int n = a.length;
        for (int i = parent(n - 1); i >= 0; i--)
            heapify(a, n, i, t);
        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i, t);
            heapify(a, i, 0, t);
        }
    }

    private static int parent(int i) {
        return (i - 1) / 2;
    }

    private static int left(int i) {
        return 2 * i + 1;
    }

    private static int right(int i) {
        return 2 * i + 2;
    }

    private static void heapify(int[] a, int heapSize, int i, PerformanceTracker t) {
        while (true) {
            int l = left(i), r = right(i);
            int largest = i;
            if (l < heapSize) {
                t.addComparison();
                t.addAccess();
                if (a[l] > a[largest])
                    largest = l;
            }
            if (r < heapSize) {
                t.addComparison();
                t.addAccess();
                if (a[r] > a[largest])
                    largest = r;
            }
            if (largest != i) {
                swap(a, i, largest, t);
                i = largest;
            } else
                break;
        }
    }

    private static void swap(int[] a, int i, int j, PerformanceTracker t) {
        int tmp = a[i];
        t.addAccess();
        a[i] = a[j];
        t.addAccess();
        t.addSwap();
        a[j] = tmp;
        t.addAccess();
        t.addSwap();
    }

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++)
            if (a[i - 1] > a[i])
                return false;
        return true;
    }
}
