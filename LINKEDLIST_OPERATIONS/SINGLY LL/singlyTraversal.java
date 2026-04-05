/*
 * Objective: Manage a Shopping Cart using a singly linked list.
 * Supports adding items, displaying the cart, counting total items,
 * and searching for a specific item. Prints user info at the end.
 */
import java.util.Scanner;

class Node {
    String item;
    Node next;

    Node(String item) {
        this.item = item;
        this.next = null;
    }
}

class ShoppingCart {
    Node head;

    // Insert at end (for initial input)
    public void addItem(String item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    // Traversal: Print all items
    public void printCart() {
        if (head == null) {
            System.out.println("Cart is empty.");
            return;
        }
        Node temp = head;
        System.out.print("Shopping Cart: ");
        while (temp != null) {
            System.out.print(temp.item + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Length of the list
    public int countItems() {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Search for an item
    public boolean searchItem(String key) {
        Node temp = head;
        while (temp != null) {
            if (temp.item.equalsIgnoreCase(key)) return true;
            temp = temp.next;
        }
        return false;
    }
}

public class singlyTraversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        System.out.println("Enter items for your shopping cart:");
        System.out.print("How many items? ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter item " + (i + 1) + ": ");
            String item = sc.nextLine();
            cart.addItem(item);
        }

        // Traversal
        System.out.println("\nShopping Cart Contents:");
        cart.printCart();

        // Length
        System.out.println("Total items: " + cart.countItems());

        // Search
        System.out.print("\nEnter item to search in cart: ");
        String key = sc.nextLine();
        if (cart.searchItem(key)) {
            System.out.println(key + " is in your cart.");
        } else {
            System.out.println(key + " is not in your cart.");
        }

        // Name and Seat No
        System.out.println("\nName: Aeman Mansoor");
        System.out.println("Seat No: EB25210006011");

        sc.close();
    }
}