package asset.heap;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.Random;

public class Benchmark {
    public static void main(String[] args) throws Exception {
        benchmark("results_heapB_" + Instant.now().getEpochSecond() + ".csv");
    }

    private static void benchmark(String filename) throws IOException {
        int[] sizes = { 100, 1000, 10000, 100000 };
        Random rnd = new Random(456);
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write("algorithm,size,trial,time_ms,comparisons,swaps,accesses\n");
            int trials = 3;
            for (int n : sizes) {
                for (int t = 1; t <= trials; t++) {
                    int[] a = rnd.ints(n, 0, 1_000_000).toArray();
                    PerformanceTracker tracker = new PerformanceTracker();
                    long start = System.nanoTime();
                    HeapSort.sort(a, tracker);
                    long end = System.nanoTime();
                    long timeMs = (end - start) / 1_000_000;
                    if (!HeapSort.isSorted(a))
                        System.err.println("HeapSort failed for n=" + n);
                    fw.write(String.format("heapB,%d,%d,%d,%d,%d,%d\n",
                            n, t, timeMs, tracker.getComparisons(), tracker.getSwaps(), tracker.getAccesses()));
                    fw.flush();
                }
            }
        }
        System.out.println("HeapSortB benchmark done. CSV saved to " + filename);
    }
}
