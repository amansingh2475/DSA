package Arrays.ClassArray;

import java.util.*;
public class CA15TraverseSpliterator {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        //System.out.println("Integer Array: "+Arrays.spliterator(arr));
        Spliterator<Integer> spliterator = Arrays.spliterator(arr);
        spliterator.forEachRemaining((n) -> System.out.println(n));
    }
}