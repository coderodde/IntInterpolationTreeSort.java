package io.github.coderodde.util.sorting;

import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntInterpolationTreeSortTest {
    
    @Test
    public void equalData() {
        int[] arr1 = Misc.getEqualElementArray();
        int[] arr2 = arr1.clone();
        
        IntInterpolationTreeSort.sort(arr1);
        Arrays.sort(arr2);
        
        assertTrue(Arrays.equals(arr1, arr2));
    }
    
    @Test
    public void sparseRandomData() {
        int[] arr1 = Misc.getSparceRandomElementArray();
        int[] arr2 = arr1.clone();
        
        IntInterpolationTreeSort.sort(arr1);
        Arrays.sort(arr2);
        
        assertTrue(Arrays.equals(arr1, arr2));
    }
    
    @Test
    public void denseRandomData() {
        int[] arr1 = Misc.getDenseRandomElementArray();
        int[] arr2 = arr1.clone();
        
        IntInterpolationTreeSort.sort(arr1);
        Arrays.sort(arr2);
        
        assertTrue(Arrays.equals(arr1, arr2));
    }
}
