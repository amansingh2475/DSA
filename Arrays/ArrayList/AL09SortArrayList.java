package Arrays.ArrayList;

import java.util.*;
public class AL09SortArrayList {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Lisa");
        names.add("Preeti");
        names.add("Jay");
        names.add("Soma");
        System.out.println("Names : " + names);
        // Sort an ArrayList using its sort() method
        // must pass a Comparator to the ArrayList.sort() method.
        names.sort(new Comparator<String>() { @Override
            public int compare(String name1, String name2){
                return name1.compareTo(name2);
            }
        });
        System.out.println("Sorted names: "+names);
    }
}
