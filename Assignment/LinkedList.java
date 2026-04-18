
// Program to Implement a Linked List (Insert, Delete, Display)
//             Ratnesh Rastogi

import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    void insert(int value) {
        Node temp = new Node(value);
        if (head == null) {
            head = temp;
            return;
        }
        Node previous = head;
        while (previous.next != null) {
            previous = previous.next;
        }
        previous.next = temp;
    }

    void delete(int value) {
        if (head == null) return;
        if (head.data == value) {
            head = head.next;
            return;
        }
        Node previous = head;
        while (previous.next != null && previous.next.data != value) {
            previous = previous.next;
        }
        if (previous.next != null) {
            previous.next = previous.next.next;
        }
    }

    void display() {
        Node current = head;
        if (current == null) {
            System.out.println("Empty");
            return;
        }
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1: insert, 2: delete, 3: show, 0: exit");
            int option = sc.nextInt();
            if (option == 0) break;

            if (option == 1) {
                System.out.print("value: ");
                int value = sc.nextInt();
                list.insert(value);
            } else if (option == 2) {
                System.out.print("delete value: ");
                int value = sc.nextInt();
                list.delete(value);
            } else if (option == 3) {
                list.display();
            }
        }
        sc.close();
    }
}
