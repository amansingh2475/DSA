package DSA.GenericProgramming;
public class gen1 {
    
    // <T> before return type indicates that T is a generic type parameter
    <T> void genPrint(T t){
        System.out.println(t);
    }

    public static void main(String[] args) {
        gen1 g=new gen1();
        g.genPrint("Hello");
        g.genPrint(123);
        g.genPrint(45.67);
    }
}
