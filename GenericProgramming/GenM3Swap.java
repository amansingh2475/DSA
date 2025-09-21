package GenericProgramming;

public class GenM3Swap {
    //static method is used so that we can call it without creating an object of the class
    public static <T>void swap(T x, T y) {
        T temp = x;
        x = y;
        y = temp;
        System.out.println("After swap a = " + x + ", b = " + y);
    }

    public static void main(String[] texzor) {
        Float x = 1.5f, y = 2.5f;  //Change any data type to test.
        System.out.println("Before swap: a = " + x + ", b = " + y);
        swap(x,y);
    }
}