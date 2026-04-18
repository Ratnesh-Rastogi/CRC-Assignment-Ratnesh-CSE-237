
// Program to Implement a Stack using Pointers (Linked List).
//             Ratnesh Rastogi

import java.util.*;

class StackNode {
    int data;
    StackNode next;

    StackNode(int x) {
        data = x;
        next = null;
    }
}

public class StackLinkedList {
    StackNode top;

    StackLinkedList() {
        top = null;
    }

    void push(int x) {
        StackNode temp = new StackNode(x);
        temp.next = top;
        top = temp;
    }

    int pop() {
        if (top == null) {
            return -1;
        }
        int val = top.data;
        top = top.next;
        return val;
    }

    void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack (top to bottom): ");
        StackNode curr = top;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackLinkedList s = new StackLinkedList();

        System.out.print("Enter number of elements to push: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            s.push(x);
        }

        s.display();

        System.out.print("How many elements to pop: ");
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            int val = s.pop();
            if (val == -1) {
                System.out.println("Stack underflow");
                break;
            } else {
                System.out.println("Popped: " + val);
            }
        }

        s.display();

        sc.close();
    }
}