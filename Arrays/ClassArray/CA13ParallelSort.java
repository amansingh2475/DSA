package Arrays.ClassArray;

public class CA13ParallelSort {
    public static void main(String[] args) {
        int intArr[] = { 30, 20, 15, 22, 35 };
        // To sort the array using parallel sort
        java.util.Arrays.parallelSort(intArr);
        System.out.println("Integer Array: "+java.util.Arrays.toString(intArr));
    }
}
