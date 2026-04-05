/*
 * Objective: Manage a Patient Queue using a singly linked list.
 * Supports deletion from beginning, end, by position, by name,
 * deleting entire queue, and displaying the queue.
 */
import java.util.Scanner;

class Node {
    String patientName;
    Node next;

    Node(String patientName) {
        this.patientName = patientName;
        this.next = null;
    }
}

class PatientQueue {
    Node head;

    // Add patient at the end
    public void addPatient(String name) {
        Node newNode = new Node(name);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    // Print queue
    public void printQueue() {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = head;
        System.out.print("Patient Queue: ");
        while (temp != null) {
            System.out.print(temp.patientName + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Delete from beginning
    public void deleteBeginning() {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Patient '" + head.patientName + "' removed from beginning (first in queue, now treated).");
        head = head.next;
    }

    // Delete from end
    public void deleteEnd() {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }
        if (head.next == null) {
            System.out.println("Patient '" + head.patientName + "' removed from end (last in queue, left before being treated).");
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) temp = temp.next;
        System.out.println("Patient '" + temp.next.patientName + "' removed from end (last in queue, left before being treated).");
        temp.next = null;
    }

    // Delete by position
    public void deleteByPosition(int pos) {
        if (head == null || pos < 1) {
            System.out.println("Invalid position or queue is empty.");
            return;
        }
        if (pos == 1) {
            deleteBeginning();
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            if (temp.next == null) {
                System.out.println("Position out of range.");
                return;
            }
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Position out of range.");
            return;
        }
        System.out.println("Patient '" + temp.next.patientName + "' removed from position " + pos + " (specific patient removed from the queue).");
        temp.next = temp.next.next;
    }

    // Delete by name
    public void deleteByName(String name) {
        if (head == null) {
            System.out.println("Queue is empty.");
            return;
        }
        if (head.patientName.equalsIgnoreCase(name)) {
            deleteBeginning();
            return;
        }
        Node temp = head;
        while (temp.next != null && !temp.next.patientName.equalsIgnoreCase(name)) temp = temp.next;
        if (temp.next == null) {
            System.out.println("Patient '" + name + "' not found in the queue.");
            return;
        }
        System.out.println("Patient '" + temp.next.patientName + "' removed by name (patient canceled appointment).");
        temp.next = temp.next.next;
    }

    // Delete entire queue
    public void deleteEntireQueue() {
        head = null;
        System.out.println("All patients removed from the queue (end of day, clearing all records).");
    }
}

public class singlyDeletion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientQueue queue = new PatientQueue();

        System.out.print("Enter number of patients in queue: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of patient " + (i + 1) + ": ");
            String name = sc.nextLine();
            queue.addPatient(name);
        }

        int choice;
        do {
            System.out.println("\nChoose deletion operation:");
            System.out.println("1. Delete from beginning");
            System.out.println("2. Delete from end");
            System.out.println("3. Delete by position");
            System.out.println("4. Delete by name");
            System.out.println("5. Delete entire queue");
            System.out.println("6. Display patient queue");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter a number 1-7.");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            int pos;
            String name;
            switch (choice) {
                case 1: queue.deleteBeginning(); break;
                case 2: queue.deleteEnd(); break;
                case 3:
                    System.out.print("Enter position to delete: ");
                    pos = sc.nextInt(); sc.nextLine();
                    queue.deleteByPosition(pos);
                    break;
                case 4:
                    System.out.print("Enter patient name to delete: ");
                    name = sc.nextLine();
                    queue.deleteByName(name);
                    break;
                case 5: queue.deleteEntireQueue(); break;
                case 6: queue.printQueue(); break;
                case 7: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice."); break;
            }
        } while (choice != 7);

        System.out.println("\nFinal Patient Queue:");
        queue.printQueue();

        System.out.println("\nName: Aeman Mansoor");
        System.out.println("Seat No: EB25210006011");

        sc.close();
    }
}