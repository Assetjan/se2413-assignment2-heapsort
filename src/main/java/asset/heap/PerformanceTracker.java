package asset.heap;

public class PerformanceTracker {
    private long comparisons = 0, swaps = 0, accesses = 0;

    public void addComparison() {
        comparisons++;
    }

    public void addSwap() {
        swaps++;
    }

    public void addAccess() {
        accesses++;
    }

    public void addAccesses(long n) {
        accesses += n;
    }

    public void reset() {
        comparisons = swaps = accesses = 0;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getAccesses() {
        return accesses;
    }

    @Override
    public String toString() {
        return String.format("comparisons=%d, swaps=%d, accesses=%d",
                comparisons, swaps, accesses);
    }
}
