import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at beginning
    void insertAtBeginning(int id) {
        Node newNode = new Node(id);

        newNode.next = head;
        head = newNode;

        System.out.println("Student Registered Successfully");
    }

    // Insert at end
    void insertAtEnd(int id) {
        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Student Registered Successfully");
    }

    // Delete registration
    void delete(int id) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.data == id) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID " + id + " Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

    // Search registration
    void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == id) {
                System.out.println("Registration ID " + id + " Found");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Registration ID " + id + " Not Found");
    }

    // Display registrations
    void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        Node temp = head;

        System.out.println("Registered Students:");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}

public class List {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList list = new LinkedList();

        int choice, id;

        while (true) {
            System.out.println("\n1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.insertAtBeginning(id);
                    break;

                case 2:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.insertAtEnd(id);
                    break;

                case 3:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.delete(id);
                    break;

                case 4:
                    System.out.print("Enter Registration ID: ");
                    id = sc.nextInt();
                    list.search(id);
                    break;

                case 5:
                    list.display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
