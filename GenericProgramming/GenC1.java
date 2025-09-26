package GenericProgramming;

class GenClass<T>{
    private T x;
    GenClass(T t){
        x=t;
    }
    public void printData(){
        System.out.println(x);
    }
}

public class GenC1{
    public static void main(String args[]){
        GenClass<Integer> g1=new GenClass<>(10);
        g1.printData();
        GenClass<String> g2=new GenClass<>("Hello");
        g2.printData();
        GenClass<Double> g3=new GenClass<>(45.67);
        g3.printData();
    }
}  

