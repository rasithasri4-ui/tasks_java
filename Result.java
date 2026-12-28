import java.util.Scanner;
class Student {
    private int roll;
    private String name;
    private int marks;
    Student(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        setMarks(marks);
    }
    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }
    int getMarks() {
        return marks;
    }
    void display() {
        String grade;
        if (marks >= 90) {
            grade = "A";
        }
        else if (marks >= 75) {
            grade = "B";
        }
        else if (marks >= 60) {
            grade = "C";
        }
        else {
            grade = "Fail";
        }
        System.out.println("Roll Number: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();
        Student s = new Student(roll, name, marks);
        s.display();
    }
}
Page 9
Java Assessment Answers | Q1–Q2
