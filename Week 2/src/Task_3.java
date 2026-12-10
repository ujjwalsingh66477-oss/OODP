class Person {
    String name;
    int age;

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {
    int employeeId;

    void displayEmployee() {
        displayPerson();
        System.out.println("Employee ID: " + employeeId);
    }
}

public class Task_3 {
    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.name = "Ujjwal";
        emp.age = 21;
        emp.employeeId = 101;

        emp.displayEmployee();
    }
}