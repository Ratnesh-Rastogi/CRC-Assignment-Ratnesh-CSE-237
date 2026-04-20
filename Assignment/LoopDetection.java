
//program to Floyd' Circle-Finding Algorithm ( Loop DetecƟon ) / Expression Evaluator
//              Ratnesh Rastogi



import java.util.*;

class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

public class LoopDetection {
    static boolean hasLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;           // move 1 step
            fast = fast.next.next;      // move 2 steps

            if (slow == fast) {
                return true;            // pointers meet -> loop exists
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // create simple linked list 1 -> 2 -> 3 -> 4
        Node head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);

        head.next = second;
        second.next = third;
        third.next = fourth;

        System.out.print("Do you want to create a loop? (1 = yes, 0 = no): ");
        int choice = sc.nextInt();
        if (choice == 1) {
            // create loop: make 4 point back to 2
            fourth.next = second;
        }

        if (hasLoop(head)) {
            System.out.println("Loop detected in linked list.");
        } else {
            System.out.println("No loop in linked list.");
        }

        sc.close();
    }
}
