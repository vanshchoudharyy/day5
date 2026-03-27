package day5;

public class Employee {

    int id;
    String name;
    String department;
    double salary;
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    Employee(int id, String name) {
        this(id, name, "Unassigned", 0.0);
    }
    Employee(int id, String name, String department) {
        this(id, name, department, 0.0);
    }

    void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Dept: " + department +
                ", Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Vansh");
        Employee e2 = new Employee(102, "Rahul", "IT");
        Employee e3 = new Employee(103, "Ankit", "HR", 50000);

        e1.display();
        e2.display();
        e3.display();
    }
}
