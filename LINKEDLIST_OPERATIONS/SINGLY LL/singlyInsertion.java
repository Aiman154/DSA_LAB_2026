/*
 * Objective: Manage a Task List using a singly linked list.
 * Supports inserting tasks at beginning, end, specific position,
 * before or after a given task, displaying the list, and shows user info.
 */
import java.util.Scanner;

class Node {
    String task;
    Node next;

    Node(String task) {
        this.task = task;
        this.next = null;
    }
}

class TaskList {
    Node head;

    public void insertAtBeginning(String task) {
        Node newNode = new Node(task);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtEnd(String task) {
        Node newNode = new Node(task);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    public void insertAtPosition(String task, int pos) {
        if (pos < 1) return;
        if (pos == 1) { insertAtBeginning(task); return; }
        Node newNode = new Node(task);
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            if (temp == null) return;
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void insertAfterTask(String task, String afterTask) {
        Node temp = head;
        while (temp != null && !temp.task.equalsIgnoreCase(afterTask)) temp = temp.next;
        if (temp == null) return;
        Node newNode = new Node(task);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void insertBeforeTask(String task, String beforeTask) {
        if (head == null) return;
        if (head.task.equalsIgnoreCase(beforeTask)) { insertAtBeginning(task); return; }
        Node prev = null, curr = head;
        while (curr != null && !curr.task.equalsIgnoreCase(beforeTask)) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) return;
        Node newNode = new Node(task);
        prev.next = newNode;
        newNode.next = curr;
    }

    public void printList() {
        if (head == null) { System.out.println("Task List is empty."); return; }
        Node temp = head;
        System.out.print("Task List: ");
        while (temp != null) {
            System.out.print(temp.task + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class singlyInsertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskList tasks = new TaskList();
        int choice;

        // Show menu only once
        System.out.println("Choose insertion operation for your Task List:");
        System.out.println("1. Insert at beginning (urgent task)");
        System.out.println("2. Insert at end (normal task)");
        System.out.println("3. Insert at specific position");
        System.out.println("4. Insert after a given task");
        System.out.println("5. Insert before a given task");
        System.out.println("6. Display Task List");
        System.out.println("7. Exit");

        do {
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
            String task, refTask;
            int pos;

            switch (choice) {
                case 1:
                    System.out.print("Enter task to insert at beginning: ");
                    task = sc.nextLine();
                    tasks.insertAtBeginning(task);
                    break;
                case 2:
                    System.out.print("Enter task to insert at end: ");
                    task = sc.nextLine();
                    tasks.insertAtEnd(task);
                    break;
                case 3:
                    System.out.print("Enter task to insert: ");
                    task = sc.nextLine();
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();
                    tasks.insertAtPosition(task, pos);
                    break;
                case 4:
                    System.out.print("Enter task to insert: ");
                    task = sc.nextLine();
                    System.out.print("Enter existing task after which to insert: ");
                    refTask = sc.nextLine();
                    tasks.insertAfterTask(task, refTask);
                    break;
                case 5:
                    System.out.print("Enter task to insert: ");
                    task = sc.nextLine();
                    System.out.print("Enter existing task before which to insert: ");
                    refTask = sc.nextLine();
                    tasks.insertBeforeTask(task, refTask);
                    break;
                case 6:
                    tasks.printList();
                    break;
                case 7:
                    System.out.println("\nFinal Task List:");
                    tasks.printList();
                    // Print Name and Seat No at the end
                    System.out.println("\nName: Aeman Mansoor");
                    System.out.println("Seat No: EB25210006011");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}