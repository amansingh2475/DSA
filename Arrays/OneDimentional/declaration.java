package Arrays.OneDimentional;

//The following program shows the different ways that an array can be declared and initialized.
public class declaration {
    public static void main(String[] args){
        float x[];
        x = new float[100];
        args=new String[10];
        boolean[] isPrime =new boolean[1000];
        int fib[] = {0,1,1,2,3,5,8,13};
        short[][][] b=new short[4][10][5];
        double a[][]={{1.1,2.2},{4.4,5.5},null,{5.5,5.6},null};
        a[4]=new double[66];
        a[4][65]=10.0;
        @SuppressWarnings("unused")
        Object[] objects={x,args,isPrime,fib,b,a};   
    }
}
