package GenericProgramming;

class Student{
    String name;
    float marks;
    Student(String name,float marks){
        this.name=name;
        this.marks=marks;
    }
}

class GenClassUDDT<T>{
    T obj;
    GenClassUDDT(T obj){
        this.obj=obj;
    }
    public T getObject(){
        return this.obj;
    }
}

public class GenC3UddT {
    public static void main(String[] args) {
        GenClassUDDT<Student> g1=new GenClassUDDT<>(new Student("Aman",78.5f));
        Student s=g1.getObject();
        System.out.println(s.name+" "+s.marks);

        GenClassUDDT<String> g2=new GenClassUDDT<>("Passed");
        String str=g2.getObject();
        System.out.println(str);
    }
    
}
