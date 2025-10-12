package Arrays.ClassArray;

import java.util.Arrays;

public class CA10BinarySearch {
    public static void main(String[] args){
        int intArr[] = { 10, 20, 15, 22, 35};
        Arrays.sort(intArr);
        int key = 22;

        // Returns the index of the search key, if it is contained in the array;
        System.out.println(key + " found at index: " + Arrays.binarySearch(intArr, key));
    
        //Binary Search method within a sub list.
        System.out.println(key + " found at index: " + Arrays.binarySearch(intArr, 1, 4, key));
    }
}
