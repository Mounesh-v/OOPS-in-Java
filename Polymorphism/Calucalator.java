package Polymorphism;

class Features{
    static void add(int a, int b){
        System.out.println(a+b);
    }

    // Method Overloadding
    static void add(double a, double b){
        System.out.println(a+b);
    }
}

public class Calucalator {
    public static void main(String[] args) {
        Features.add(2,3);
        Features.add(2.2,3.2);
    }
}
