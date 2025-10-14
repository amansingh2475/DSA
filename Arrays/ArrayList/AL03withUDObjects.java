package Arrays.ArrayList;
import java.util.*;
class Person{
    private String name;
    private int age;
    Person(String name, int age){
        this.name=name;
        this.age=age;
    }
    public void printData(){
        System.out.println("Name: "+name+", Age: "+age);
    }
}
public class AL03withUDObjects {
    public static void main(String[] args){
        ArrayList<Person> people=new ArrayList<Person>();
        people.add(new Person("Aman",20));
        Person p1=new Person("Krishna",21); //create new object
        people.add(p1); //add object to arraylist
        people.forEach(person -> person.printData());
    }
}