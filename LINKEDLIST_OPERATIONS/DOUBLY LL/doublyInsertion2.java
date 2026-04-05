import java.util.Scanner;

// Objective: Manage a YouTube Watchlist using a doubly linked list (insertion & traversal)
class Node {
    String video;
    Node prev;
    Node next;

    Node(String video) {
        this.video = video;
        this.prev = null;
        this.next = null;
    }
}

class Watchlist {
    Node head;
    Node tail;

    // Insert at beginning
    public void insertAtBeginning(String video) {
        Node newNode = new Node(video);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Insert at end
    public void insertAtEnd(String video) {
        Node newNode = new Node(video);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Insert at position
    public void insertAtPosition(String video, int pos) {
        if (pos < 1) return;
        if (pos == 1) { insertAtBeginning(video); return; }
        Node newNode = new Node(video);
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            if (temp == null) return;
            temp = temp.next;
        }
        if (temp == null || temp.next == null) { insertAtEnd(video); return; }
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    // Insert after a video
    public void insertAfterVideo(String video, String afterVideo) {
        Node temp = head;
        while (temp != null && !temp.video.equalsIgnoreCase(afterVideo)) temp = temp.next;
        if (temp == null) return;
        Node newNode = new Node(video);
        newNode.next = temp.next;
        newNode.prev = temp;
        if (temp.next != null) temp.next.prev = newNode;
        else tail = newNode; // updating tail if inserted at end
        temp.next = newNode;
    }

    // Insert before a video
    public void insertBeforeVideo(String video, String beforeVideo) {
        Node temp = head;
        while (temp != null && !temp.video.equalsIgnoreCase(beforeVideo)) temp = temp.next;
        if (temp == null) return;
        Node newNode = new Node(video);
        newNode.next = temp;
        newNode.prev = temp.prev;
        if (temp.prev != null) temp.prev.next = newNode;
        else head = newNode; // updating head if inserted at beginning
        temp.prev = newNode;
    }

    // Display forward
    public void displayForward() {
        Node temp = head;
        System.out.print("Watchlist (Forward): ");
        while (temp != null) {
            System.out.print(temp.video + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Display backward
    public void displayBackward() {
        Node temp = tail;
        System.out.print("Watchlist (Backward): ");
        while (temp != null) {
            System.out.print(temp.video + " -> ");
            temp = temp.prev;
        }
        System.out.println("null");
    }
}

public class doublyInsertion2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Watchlist watchlist = new Watchlist();
        int choice;

        System.out.println("YouTube Watchlist Manager:");
        System.out.println("1. Insert at beginning");
        System.out.println("2. Insert at end");
        System.out.println("3. Insert at specific position");
        System.out.println("4. Insert after a video");
        System.out.println("5. Insert before a video");
        System.out.println("6. Display watchlist forward");
        System.out.println("7. Display watchlist backward");
        System.out.println("8. Exit");

        do {
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
            String video, refVideo;
            int pos;

            switch (choice) {
                case 1:
                    System.out.print("Enter video to insert at beginning: ");
                    video = sc.nextLine();
                    watchlist.insertAtBeginning(video);
                    break;
                case 2:
                    System.out.print("Enter video to insert at end: ");
                    video = sc.nextLine();
                    watchlist.insertAtEnd(video);
                    break;
                case 3:
                    System.out.print("Enter video to insert: ");
                    video = sc.nextLine();
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();
                    watchlist.insertAtPosition(video, pos);
                    break;
                case 4:
                    System.out.print("Enter video to insert: ");
                    video = sc.nextLine();
                    System.out.print("Enter existing video after which to insert: ");
                    refVideo = sc.nextLine();
                    watchlist.insertAfterVideo(video, refVideo);
                    break;
                case 5:
                    System.out.print("Enter video to insert: ");
                    video = sc.nextLine();
                    System.out.print("Enter existing video before which to insert: ");
                    refVideo = sc.nextLine();
                    watchlist.insertBeforeVideo(video, refVideo);
                    break;
                case 6:
                    watchlist.displayForward();
                    break;
                case 7:
                    watchlist.displayBackward();
                    break;
                case 8:
                    System.out.println("\nExiting YouTube Watchlist Manager.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);

        // Print Name & Seat No at the end
        System.out.println("\nName: Aeman Mansoor");
        System.out.println("Seat No: EB25210006011");

        sc.close();
    }
}