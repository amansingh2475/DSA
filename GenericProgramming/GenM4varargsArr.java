package GenericProgramming;

public class GenM4varargsArr {
    static void varargs(int[] s){
        for(int s1:s){
            System.out.print(" "+s1);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        varargs(new int[]{2,3,4,5});
        varargs(new int[]{1,2});
        // varargs(); //cannot be called with no arguments as it expects an int array
    }
}
