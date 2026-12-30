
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

    // Emergency registration at beginning
    void insertAtBeginning(int id) {
        Node newNode = new Node(id);

        newNode.next = head;
        head = newNode;

        System.out.println("Emergency Patient Registered Successfully");
    }

    // Normal registration at end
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

        System.out.println("Patient Registered Successfully");
    }

    // Patient discharge
    void delete(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.data == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.data != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    // Search patient and display position
    void search(int id) {
        Node temp = head;
        int position = 1;

        while (temp != null) {
            if (temp.data == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    // Display patient queue
    void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}

public class QueueManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();

        int choice, id;

        while (true) {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    list.insertAtBeginning(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    list.insertAtEnd(id);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    list.delete(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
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
