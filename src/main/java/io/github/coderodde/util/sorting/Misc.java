package io.github.coderodde.util.sorting;

import java.util.Random;

/**
 *
 */
public final class Misc {
    
    private static final int ARRAY_LENGTH = 5_000_000;
    private static final int UPPER_BOUND  = 1_000;
    private static final Random RANDOM    = new Random(13L);
    
    private Misc() {}
    
    public static int[] getEqualElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = 2;
        }
        
        return array;
    }
    
    public static int[] getSparceRandomElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = RANDOM.nextInt();
        }
        
        return array;
    }
    
    public static int[] getDenseRandomElementArray() {
        int[] array = new int[ARRAY_LENGTH];
        
        for (int i = 0; i < array.length; ++i) {
            array[i] = RANDOM.nextInt(UPPER_BOUND);
        }
        
        return array;
    }
}
