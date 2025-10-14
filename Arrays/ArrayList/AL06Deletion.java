package Arrays.ArrayList;

import java.util.ArrayList;
import java.util.function.Predicate;
public class AL06Deletion {
    public static void main(String[] args) {
        ArrayList<String> langs= new ArrayList<String>();
        // Add elements into the collection
        langs.add("C");
        langs.add("C++");
        langs.add("Java");
        langs.add("Python");
        langs.add("R");
        langs.add("Spark");
        System.out.println("Initial List: "+langs);

        // Removing elements from the collection
        langs.remove(5); // Remove the element at index `5`
        System.out.println("After remove(5): " + langs);
        // Remove the first occurrence of the given element from the ArrayList
        boolean status = langs.remove("Smalltalk");
        System.out.println("Smalltalk is removed : " + status);
        // Remove all the elements that exist in a given collection
        ArrayList<String> script = new ArrayList<String>();
        script.add("SQL");
        script.add("Python");
        script.add("Javascript");
        langs.removeAll(script);
        System.out.println("After Script Removal: "+langs);

        // Remove all the elements that satisfy the given predicate
        langs.removeIf(new Predicate<String>() {@Override
        public boolean test(String s) {
            return s.startsWith("C");
        }});
        /*The above removeIf can also be written using lambda expression
         * like this: langs.removeIf(s->s.startsWith("C"));
         */
        System.out.println("After removing all elements that starts with \"c\": "+langs);
        langs.clear();
        System.out.println("List is empty? "+langs.isEmpty());
    }
}
