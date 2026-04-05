import java.util.Scanner;

// Manage student marks using doubly linked list with deletion operations
class Node {
    int marks;
    Node prev, next;

    Node(int marks) {
        this.marks = marks;
        this.prev = null;
        this.next = null;
    }
}

class StudentMarksList {
    Node head, tail;

    public void addMarks(int marks) {
        Node newNode = new Node(marks);
        if (head == null) { head = tail = newNode; return; }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void deleteFromBeginning() {
        if (head == null) { System.out.println("List is empty."); return; }
        System.out.println("Deleting marks " + head.marks + " from beginning.");
        if (head == tail) head = tail = null;
        else { head = head.next; head.prev = null; }
    }

    public void deleteFromEnd() {
        if (tail == null) { System.out.println("List is empty."); return; }
        System.out.println("Deleting marks " + tail.marks + " from end.");
        if (head == tail) head = tail = null;
        else { tail = tail.prev; tail.next = null; }
    }

    public void deleteByPosition(int pos) {
        if (head == null) { System.out.println("List is empty."); return; }
        Node temp = head;
        int count = 1;
        while (temp != null && count < pos) { temp = temp.next; count++; }
        if (temp == null) { System.out.println("Position out of range."); return; }
        System.out.println("Deleting marks " + temp.marks + " at position " + pos + ".");
        if (temp == head) deleteFromBeginning();
        else if (temp == tail) deleteFromEnd();
        else { temp.prev.next = temp.next; temp.next.prev = temp.prev; }
    }

    public void deleteByValue(int value) {
        Node temp = head;
        while (temp != null && temp.marks != value) temp = temp.next;
        if (temp == null) { System.out.println("Marks " + value + " not found."); return; }
        System.out.println("Deleting marks " + temp.marks + " from list.");
        if (temp == head) deleteFromBeginning();
        else if (temp == tail) deleteFromEnd();
        else { temp.prev.next = temp.next; temp.next.prev = temp.prev; }
    }

    public void deleteEntireList() { head = tail = null; System.out.println("All marks deleted. List is empty."); }

    public void printForward() {
        if (head == null) { System.out.println("Marks list is empty."); return; }
        Node temp = head;
        System.out.print("Marks List (Forward): ");
        while (temp != null) { System.out.print(temp.marks + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    public void printBackward() {
        if (tail == null) { System.out.println("Marks list is empty."); return; }
        Node temp = tail;
        System.out.print("Marks List (Backward): ");
        while (temp != null) { System.out.print(temp.marks + " -> "); temp = temp.prev; }
        System.out.println("null");
    }
}

public class doublyDeletion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentMarksList marksList = new StudentMarksList();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks for student " + i + ": ");
            int marks = sc.nextInt();
            marksList.addMarks(marks);
        }

        int choice;
        do {
            System.out.println("\nDeletion Operations Menu:");
            System.out.println("1. Delete from beginning");
            System.out.println("2. Delete from end");
            System.out.println("3. Delete by position");
            System.out.println("4. Delete by value");
            System.out.println("5. Delete entire list");
            System.out.println("6. Display list forward");
            System.out.println("7. Display list backward");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: marksList.deleteFromBeginning(); break;
                case 2: marksList.deleteFromEnd(); break;
                case 3:
                    System.out.print("Enter position to delete: "); 
                    marksList.deleteByPosition(sc.nextInt()); break;
                case 4:
                    System.out.print("Enter marks value to delete: "); 
                    marksList.deleteByValue(sc.nextInt()); break;
                case 5: marksList.deleteEntireList(); break;
                case 6: marksList.printForward(); break;
                case 7: marksList.printBackward(); break;
                case 8: System.out.println("\nExiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        System.out.println("\nName: Aeman Mansoor");
        System.out.println("Seat No: EB25210006011");
        sc.close();
    }
}