package asset.heap;

import org.junit.jupiter.api.Test;

import asset.heap.HeapSort;
import asset.heap.PerformanceTracker;

import static org.junit.jupiter.api.Assertions.*;

public class HeapSortTest {
    @Test
    public void empty() {
        int[] a = {};
        PerformanceTracker t = new PerformanceTracker();
        HeapSort.sort(a, t);
        assertArrayEquals(new int[] {}, a);
    }

    @Test
    public void single() {
        int[] a = { 7 };
        PerformanceTracker t = new PerformanceTracker();
        HeapSort.sort(a, t);
        assertArrayEquals(new int[] { 7 }, a);
    }

    @Test
    public void duplicates() {
        int[] a = { 3, 3, 3, 3 };
        PerformanceTracker t = new PerformanceTracker();
        HeapSort.sort(a, t);
        assertArrayEquals(new int[] { 3, 3, 3, 3 }, a);
    }

    @Test
    public void sorted() {
        int[] a = { 1, 2, 3, 4, 5 };
        PerformanceTracker t = new PerformanceTracker();
        HeapSort.sort(a, t);
        assertArrayEquals(new int[] { 1, 2, 3, 4, 5 }, a);
    }

    @Test
    public void reversed() {
        int[] a = { 5, 4, 3, 2, 1 };
        PerformanceTracker t = new PerformanceTracker();
        HeapSort.sort(a, t);
        assertArrayEquals(new int[] { 1, 2, 3, 4, 5 }, a);
    }
}
