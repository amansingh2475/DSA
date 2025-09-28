package Arrays.ArrayList;

import java.util.*;
class Insaan{
    private String name;
    private Integer age;
    public Insaan(String name, Integer age)
    {
        this.name=name;
        this.age=age;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public Integer getAge(){
        return age;
    }
    public void setAge(Integer age){
        this.age=age;
    }
    @Override
    public String toString(){
        return "{"+"name='"+ name + '\'' +
        ", age=" + age +
        '}';
    }
}
public class AL10SortCustomComparator {
    public static void main(String[] args) {
        List<Insaan> people = new ArrayList<>();
        people.add(new Insaan("Sachin", 47));
        people.add(new Insaan("Chris", 34));
        people.add(new Insaan("Rajeev", 25));
        people.add(new Insaan("David", 31));
        System.out.println("Insaan List : " + people);
        //Sort People by their Age
        people.sort((Insaan1, Insaan2) -> {
        return Insaan1.getAge()-Insaan2.getAge();
        });
        //A more concise way of writing the above sorting function
        people.sort(Comparator.comparingInt(Insaan::getAge));
        System.out.println("Sorted Insaan List by Age : " + people);
        // Sort using Collections.sort() method by passing the custom Comparator
        Collections.sort(people, Comparator.comparing(Insaan::getName));
        System.out.println("Sorted Insaan List by Name : " + people);
    }
}