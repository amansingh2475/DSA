package Arrays.ArrayList;
import java.util.*;
public class AL05AccessingObjects {
    public static void main(String args[]){
        ArrayList<String> sports=new ArrayList<>();
        System.out.println("Is sports list empty: "+sports.isEmpty());
        sports.add("Cricket");
        sports.add("Football");
        sports.add("Hockey");
        sports.add("Badminton");
        sports.add("Atheletics");
        sports.add("Kabaddi");

        System.out.println("Here are top "+sports.size()+" Sports");
        System.out.println(sports);

        System.out.println("Most Popular Sport: "+sports.get(0));
        System.out.println("Last sport in the list: "+sports.get(sports.size()-1));

        sports.set(4,"Kho-Kho");
        System.out.println(sports);
    }
}
