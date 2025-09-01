package Abstarction;

public interface MyBank {
    void write();
    // Decalres only
}

class Sbi implements MyBank{
    public void write(){
        System.out.println("Sbi read");
    }
}
