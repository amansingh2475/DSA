package GenericProgramming;

public class GenM5varargsObj {
    public static void varargs(Object ...s){
        for(Object s1:s){
            System.out.print(" "+s1);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        varargs(2,3,4,5);
        varargs("Hello",123,45.67); //can take mixed data types
        varargs(); //can be called with no arguments as well
    }
}
