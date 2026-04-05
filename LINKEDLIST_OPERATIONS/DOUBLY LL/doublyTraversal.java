import java.util.Scanner;

// Objective: Manage a car ride service using a doubly linked list (add, traverse, count, search)
class RideNode {
    String ride;       // pickup -> drop
    RideNode next;     // next ride
    RideNode prev;     // previous ride

    RideNode(String ride) {
        this.ride = ride;
        this.next = null;
        this.prev = null;
    }
}

class RideList {
    RideNode head;
    RideNode tail;

    // Add ride at end
    public void addRide(String ride) {
        RideNode newNode = new RideNode(ride);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Forward traversal
    public void printForward() {
        if (head == null) {
            System.out.println("No rides booked.");
            return;
        }
        RideNode temp = head;
        System.out.print("Rides (Earliest → Latest): ");
        while (temp != null) {
            System.out.print(temp.ride);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Backward traversal
    public void printBackward() {
        if (tail == null) {
            System.out.println("No rides booked.");
            return;
        }
        RideNode temp = tail;
        System.out.print("Rides (Latest → Earliest): ");
        while (temp != null) {
            System.out.print(temp.ride);
            if (temp.prev != null) System.out.print(" -> ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // Count rides
    public int countRides() {
        int count = 0;
        RideNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Search ride
    public boolean searchRide(String key) {
        RideNode temp = head;
        while (temp != null) {
            if (temp.ride.equalsIgnoreCase(key)) return true;
            temp = temp.next;
        }
        return false;
    }
}

public class doublyTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RideList rides = new RideList();

        System.out.println("Enter your ride bookings:");

        System.out.print("How many rides to book? ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter ride " + i + " (pickup -> drop): ");
            String ride = sc.nextLine();
            rides.addRide(ride);
        }

        // Traversals
        System.out.println();
        rides.printForward();
        rides.printBackward();

        // Count rides
        System.out.println("Total rides booked: " + rides.countRides());

        // Search a ride
        System.out.print("\nEnter a ride to search: ");
        String searchRide = sc.nextLine();
        if (rides.searchRide(searchRide)) {
            System.out.println(searchRide + " is in your bookings.");
        } else {
            System.out.println(searchRide + " is NOT in your bookings.");
        }

        // Name and Seat No
        System.out.println("\nName: Aeman Mansoor");
        System.out.println("Seat No: EB25210006011");

        sc.close();
    }
}