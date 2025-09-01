class Employee {
    private int empId = 2;
    private static int basicSalary = 20000;
    private int incentive = 350;
    private int ph = 0;
    private String name;

    // By default constructor
    Employee(){
        ph = 1234567890;
        name = "Default Constructor";
    }

    // Constructor
    Employee(int phoneNo, String empName){
        ph = phoneNo;
        name = empName;
    }

    private void countSalary() {
        System.out.println(basicSalary + incentive);
    }

    //Getter and Setter 
    int getBasicsalary(){
        return basicSalary;
    }
    String getName(){
        return name;
    }
    int getPh(){
        return ph;
    }

    void setPh(int ph){
        this.ph = ph; //This.name =>class Member 
    }

    void setName(String name){
        this.name = name;
    }
}