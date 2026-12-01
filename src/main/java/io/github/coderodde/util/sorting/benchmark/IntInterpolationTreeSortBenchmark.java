package io.github.coderodde.util.sorting.benchmark;

import io.github.coderodde.util.sorting.IntInterpolationTreeSort;
import io.github.coderodde.util.sorting.IntTreeSort;
import static io.github.coderodde.util.sorting.Misc.getDenseRandomElementArray;
import static io.github.coderodde.util.sorting.Misc.getEqualElementArray;
import static io.github.coderodde.util.sorting.Misc.getSparceRandomElementArray;
import java.util.Arrays;

/**
 *
 */
public final class IntInterpolationTreeSortBenchmark {
    
    private IntInterpolationTreeSortBenchmark() {}
    
    public static void main(String[] args) {
        for (int i = 0; i < 5; ++i) {
            System.out.println("### BENCHMARK " + (i + 1) + " ###");
            
            benchmark();
            
            System.out.println();
        }
    }
    
    private static void benchmark() {
        System.out.println("=== Equals data ===");
        
        benchmarkImpl(getEqualElementArray());
        
        System.out.println();
        System.out.println("=== Sparse random data ===");
        
        benchmarkImpl(getSparceRandomElementArray());
        
        System.out.println();
        System.out.println("=== Dense random data ===");
        
        benchmarkImpl(getDenseRandomElementArray());
    }
    
    private static void benchmarkImpl(int[] array) {
        int[] array1 = array.clone();
        int[] array2 = array.clone();
        int[] array3 = array.clone();
        
        // Arrays.sort
        long startTime = System.currentTimeMillis();
        
        Arrays.sort(array1);
        
        long duration = System.currentTimeMillis() - startTime;
        
        System.out.println("Arrays.sort in " + duration + " milliseconds.");
        
        // IntTreeSort
        startTime = System.currentTimeMillis();
        
        IntTreeSort.sort(array2);
        
        duration = System.currentTimeMillis() - startTime;
        
        System.out.println("IntTreeSort in " + duration + " milliseconds.");
        
        // IntInterpolationTreeSort
        startTime = System.currentTimeMillis();
        
        IntInterpolationTreeSort.sort(array3);
        
        duration = System.currentTimeMillis() - startTime;
        
        System.out.println("IntInterpolationTreeSort in " + duration + " milliseconds.");
        
        System.out.println(
            "Algorithms agree: " + 
            (Arrays.equals(array1, array2) && 
             Arrays.equals(array1, array3)));
    }
}
