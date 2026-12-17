package week2;

class Baby {
    String age;

    Baby(String age){
        this.age = age;
    }
}
public class ConstructorExample {
    public static void main(String[] args) {
        Baby obj = new Baby( "15");

        System.out.println(obj.age);


    }
/*
constructor
it is a special type of method (but not a method)
no return type
name should be same as class name
it is used to initialize an object
it is called when an object is created
 */
}
