
// Program to Implement a Doubly Linked List.
//             Ratnesh Rastogi

import java.util.Scanner;

class DNode {
    int data;
    DNode prev, next;
    
    DNode(int d) {
        data = d;
    }
}

public class Doubly_Linked_List {
    DNode head;
    
    void insertEnd(int x) {
        DNode n = new DNode(x);
        if (head == null) {
            head = n;
            return;
        }
        DNode t = head;
        while (t.next != null) t = t.next;
        t.next = n;
        n.prev = t;
    }
    
    void delete(int x) {
        if (head == null) return;
        DNode t = head;
        while (t != null && t.data != x) t = t.next;
        if (t == null) return;
        if (t.prev != null) t.prev.next = t.next;
        else head = t.next;
        if (t.next != null) t.next.prev = t.prev;
    }
    
    void display() {
        DNode t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Doubly_Linked_List l = new Doubly_Linked_List();
        
        l.insertEnd(10);
        l.insertEnd(20);
        l.insertEnd(30);
        l.display();
        
        l.delete(20);
        l.display();
        
        sc.close();
    }
}