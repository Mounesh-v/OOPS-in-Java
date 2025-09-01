import MyPackage.MyClass;

public class Test {
    public static void main(String[] args) {
        // Method1
        // 1.Constructor With Parameter
        Employee engineer = new Employee(21, "Shivam");// Object
        System.out.println(engineer.getBasicsalary());// Access the basic salary from Employee.java class
        System.out.println(engineer.getName());
        System.out.println(engineer.getPh());

        //2.Default constructor
        Employee engineer2 = new Employee(); 
        System.out.println("Before setting = " + engineer2.getPh());
        System.out.println("Before setting = " + engineer2.getName());
        engineer2.setPh(333333);
        engineer2.setName("Updated Name");
        System.out.println("After Setting = " + engineer2.getPh());
        System.out.println("After Setting = " + engineer2.getName());


        // Method2
        // System.out.println(Employee.basicSalary);

        // Package
        MyClass myClass = new MyClass();
        myClass.print();
    }
}
