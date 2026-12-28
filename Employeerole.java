import java.util.Scanner;
class Employee {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    double calculateSalary() {
        return salary;
    }
}
class Developer extends Employee {
    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }
    @Override
    double calculateSalary() {
        return salary + (salary * 20 / 100);
    }
}
class Manager extends Employee {
    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }
    @Override
    double calculateSalary() {
        return salary + (salary * 40 / 100);
    }
}
class Employeerole {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();
        Employee e;
        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer(id, name, salary);
        }
        else {
            e = new Manager(id, name, salary);
        }
        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}
