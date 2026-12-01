package io.github.coderodde.util.sorting.benchmark;

import io.github.coderodde.util.sorting.IntInterpolationTreeSort;
import io.github.coderodde.util.sorting.IntTreeSort;
import java.util.Arrays;
import java.util.Random;

/**
 *
 */
public final class IntInterpolationTreeSortBenchmark {
    
    private static final int ARRAY_LENGTH = 5_000_000;
    private static final int UPPER_BOUND  = 1_000;
    private static final Random RANDOM    = new Random(13L);
    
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
    
    private static int[] getEqualElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = 2;
        }
        
        return array;
    }
    
    private static int[] getSparceRandomElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = RANDOM.nextInt();
        }
        
        return array;
    }
    
    private static int[] getDenseRandomElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = RANDOM.nextInt(UPPER_BOUND);
        }
        
        return array;
    }
}
