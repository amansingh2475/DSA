package Arrays.ArrayList;

import java.util.*;;
public class AL04Insertion
{
    public static void main(String args[])
    {
        ArrayList<Integer> odd= new ArrayList<Integer>();
        odd.add(1);
        odd.add(3);
        odd.add(5);
        odd.add(7);
        odd.add(9);
        System.out.println(odd);

        ArrayList<Integer> numbers=new ArrayList<>(odd);
        numbers.add(1,2);
        System.out.println(numbers);

        ArrayList<Integer> even=new ArrayList<>();
        even.add(4);
        even.add(6);

        numbers.addAll(even);
        System.out.println(numbers);

        ArrayList<Integer> any=new ArrayList<>();
        any.add(8);
        any.add(11);

        numbers.addAll(5, any);
        numbers.add(0,0);
        System.out.println(numbers);

        //numbers.add(100, 999);
        //IndexOutOfBoundsException
    }
}