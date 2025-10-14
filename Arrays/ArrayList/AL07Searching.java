package Arrays.ArrayList;

import java.util.ArrayList;

public class AL07Searching {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>();
        names.add("John");
        names.add("Alice");
        names.add("Bob");
        names.add("Steve");
        names.add("John");
        names.add("Steve");
        names.add("Maria");
        
        System.out.println("Bob exists? "+names.contains("Bob"));

        System.out.println("IndexOf \"Steve\": "+names.indexOf("Steve"));
        System.out.println("IndexOf \"Mark\": "+names.indexOf("Mark"));

        System.out.println("LastIndexOf \"John\": "+names.lastIndexOf("John"));
        System.out.println("LastIndexOf \"Bill\": "+names.lastIndexOf("Bill"));
    }

}
