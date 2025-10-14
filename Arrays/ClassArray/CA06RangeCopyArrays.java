package Arrays.ClassArray;

import java.util.Arrays;
public class CA06RangeCopyArrays {
    public static void main(String[] args){
        int intArr[] = { 10, 20, 15, 22, 35}; // Get an array of int
        // To print the elements in one line
        System.out.println("Integer Array: " + Arrays.toString(intArr));
        System.out.println("\nNew Arrays by copyOfRange:\n");
        System.out.println("Integer Array: " + Arrays.toString(Arrays.copyOfRange(intArr, 1, 3)));
    }
}
