package Arrays.ArrayList;
import java.util.*;
public class AL02newCollectionFromExisting {
    public static void main (String[] args){
        ArrayList<Integer> aList=new ArrayList<Integer>();
        aList.add(1);
        aList.add(8);
        aList.add(10);
        aList.add(18);
        ArrayList<Integer> num=new ArrayList<Integer>(aList);
        num.add(7);
        num.add(45);
        System.out.println(aList);
        System.out.println(num);
    }
}
