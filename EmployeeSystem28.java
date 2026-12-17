class Employee {
    void work() {
        System.out.println("Employee works");
    }
}

class Manager extends Employee {
}

class Developer extends Employee {
}

public class Main {
    public static void main(String[] args) {
        new Manager().work();
        new Developer().work();
    }
}