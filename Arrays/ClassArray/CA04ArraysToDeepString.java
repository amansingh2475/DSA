package Arrays.ClassArray;

import java.util.Arrays;
public class CA04ArraysToDeepString {
    public static void main(String[] args){
        // Get the Array
        int intArr[][] = { { 10, 20, 15, 22, 35} };
        // To get the deep String of the arrays
        System.out.println("Integer Array: "+ Arrays.deepToString(intArr));
    }
}
/*Although intArr is a primitive 2D array (int[][]), it is actually an array of int[],
and in Java, arrays (even of primitives) are objects.
So, int[][] is treated as an Object[] containing int[] elements.
Arrays.deepToString() works because it recursively calls Arrays.toString()
on each int[] inside the outer array.*/
