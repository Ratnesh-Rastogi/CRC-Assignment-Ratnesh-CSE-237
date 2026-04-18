
// Program to Reverse a Linked List.
//             Ratnesh Rastogi


class SNode {
    int data;
    SNode next;
    SNode(int d) {
        data = d;
    }
}

public class Reverse_LinkedList {
    SNode head;
    
    void insertEnd(int x) {
        SNode n = new SNode(x);
        if (head == null) {
            head = n;
            return;
        }
        SNode t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }
    
    void reverse() {
        SNode prev = null;
        SNode curr = head;
        while (curr != null) {
            SNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    
    void display() {
        SNode t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Reverse_LinkedList l = new Reverse_LinkedList();
        l.insertEnd(10);
        l.insertEnd(20);
        l.insertEnd(30);
        l.display();
        l.reverse();
        l.display();
    }
}