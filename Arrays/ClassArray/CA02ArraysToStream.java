package Arrays.ClassArray;

import java.util.Arrays;
public class CA02ArraysToStream {
    public static void main(String[] args){
        // Get the Array
        int arr[] = { 10, 20, 15, 22, 35};
        // To get the Stream from the array
        System.out.println("Integer Array: "+ Arrays.stream(arr));
    }
}
