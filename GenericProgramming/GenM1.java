package GenericProgramming;
public class GenM1 {
    
    // <T> before return type indicates that T is a generic type parameter
    <T> void genPrint(T t){
        System.out.println(t);
    }

    public static void main(String[] args) {
        GenM1 g=new GenM1();
        g.genPrint("Hello");
        g.genPrint(123);
        g.genPrint(45.67);
    }
}
