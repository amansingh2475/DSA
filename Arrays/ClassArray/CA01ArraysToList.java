package Arrays.ClassArray;

// This program illustrates the use of asList() method.
import java.util.Arrays;
public class CA01ArraysToList {
    public static void main(String[] args) {
        Integer arr[] = { 10, 20, 15, 22, 35};
        // To convert the elements as List
        // in case of primitive it gives "Integer Array as List: [[I@7ad041f3]".
        System.out.println("Integer Array as List: "+ Arrays.asList(arr)); 
    }
}