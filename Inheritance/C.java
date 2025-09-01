package Inheritance;

public class C {
    // Multilevel Inheritance
    String name= "Ravi";
    String surname = "Shukla";
    int prop = 20;
}

class B extends C{
    String name = "Rohit";
    int prop = 30;
}

class A extends B{
    String name = "Rajesh";
}


// class Run{
//     public static void main(String[] args) {
//         A a = new A();
//         System.out.print(a.name);
//         System.out.println(" "+ a.surname);
//     }
// }