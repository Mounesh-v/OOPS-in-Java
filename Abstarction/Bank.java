package Abstarction;

public abstract class Bank {
    String name;

    abstract void readData();

    abstract void writeData();
}

// Features of Abstract Class
// Extends means "is a"
class Admin extends Bank {
    void readData() {
    }

    void writeData() {
    }
}

class Marketing extends Bank {
    void readData() {
    }

    void writeData() {
    }
}