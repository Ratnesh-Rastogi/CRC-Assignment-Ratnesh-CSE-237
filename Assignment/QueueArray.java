
// Program to Implement a Queue using Arrays
//             Ratnesh Rastogi

import java.util.*;

public class QueueArray {
    int[] a;
    int front, rear, size;
    
    QueueArray(int n) {
        a = new int[n];
        front = 0;
        rear = -1;
        size = 0;
    }
    
    void enqueue(int x) {
        if (size == a.length) return;
        rear = (rear + 1) % a.length;
        a[rear] = x;
        size++;
    }
    
    int dequeue() {
        if (size == 0) return -1;
        int val = a[front];
        front = (front + 1) % a.length;
        size--;
        return val;
    }
    
    void display() {
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % a.length;
            System.out.print(a[idx] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter queue size: ");
        int n = sc.nextInt();
        QueueArray q = new QueueArray(n);
        
        System.out.print("Enter number of elements to enqueue: ");
        int m = sc.nextInt();
        System.out.println("Enter " + m + " elements:");
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            q.enqueue(x);
        }
        
        System.out.print("Queue now: ");
        q.display();
        
        System.out.print("How many elements to dequeue: ");
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            q.dequeue();
        }
        
        System.out.print("Queue after dequeue: ");
        q.display();
        
        sc.close();
    }
}

