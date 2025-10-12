package Arrays.OneDimentional;

import java.util.Scanner;

public class oneD1Init {
    int a[]=new int[20];
    int size;
    void loadArray(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array < 20: ");
        size=sc.nextInt();
        for(int i=0;i<size;i++){
            System.out.println("Enter element "+(i+1)+": ");
            a[i]=sc.nextInt();
        }
        System.out.println("Length of the array is: "+a.length);
        System.out.println(a);
        sc.close();
    }
    public static void main(String[] args){
        oneD1Init obj=new oneD1Init();
        obj.loadArray();
    }
}
