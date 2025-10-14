package Arrays.ArrayList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class AL08SortCollection {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();
        numbers.add(13);
        numbers.add(7);
        numbers.add(18);
        numbers.add(5);
        numbers.add(2);

        System.out.println("Before: "+numbers);
        Collections.sort(numbers);
        System.out.println("After:"+ numbers);
    }
}
