package DSA.GenericProgramming;
public class gen2 {
    
    // <T> before return type indicates that T is a generic type parameter
    static<T> void genPrint(T t){
        System.out.println (t.getClass().getName()+":"+t);
    }

    public static void main(String[] args) {
        genPrint("Hello");
        genPrint(123);
        genPrint(45.67);
    }
}
