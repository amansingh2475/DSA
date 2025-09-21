package GenericProgramming;

public class GenM6Ellipsis {
    static void varargs(int ...s){
        for(int s1:s){
            System.out.print(s1);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        varargs(2,3,4,5);
        varargs(1,2);
        varargs(); //can be called with no arguments as well
    }
}
