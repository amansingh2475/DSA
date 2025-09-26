package GenericProgramming;

class GenArr<T>{
    T arr[];
    GenArr(T[] x){
        arr=x;
    }
    T getData(int i){
        return arr[i];
    }
    void printData(){
        for(T x:arr)
            System.out.print(x+" ");
        System.out.println();
    }
    void reverse(T[] b){
        int front=0,rear=b.length-1;
        T temp;
        while(front<rear){
            temp=b[front];
            b[front]=b[rear];
            b[rear]=temp;
            front++;
            rear--;
        }
    }
}

public class GenC2Arr {
    public static void main(String[] args) {
        Integer arr1[]={1,2,3,4,5};
        GenArr<Integer> g1=new GenArr<>(arr1);
        g1.printData();
        g1.reverse(arr1);
        g1.printData();

        String arr2[]={"Hello","World","Java","Generics"};
        GenArr<String> g2=new GenArr<>(arr2);
        g2.printData();
        g2.reverse(arr2);
        g2.printData();
        Double arr3[]={1.1,2.2,3.3,4.4};
        GenArr<Double> g3=new GenArr<>(arr3);
        g3.printData();
        g3.reverse(arr3);
        g3.printData();  
    }
}
