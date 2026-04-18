
// Program to Implement a Stack using Arrays.
//             Ratnesh Rastogi

import java.util.*;

public class StackArray {
    int[] a;
    int top;
    
    StackArray(int n) {
        a = new int[n];
        top = -1;
    }
    
    void push(int x) {
        if (top == a.length - 1) return;
        a[++top] = x;
    }
    
    int pop() {
        if (top == -1) return -1;
        return a[top--];
    }
    
    void display() {
        for (int i = top; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter stack size: ");
        int n = sc.nextInt();
        StackArray s = new StackArray(n);
        
        System.out.print("Enter number of elements to push: ");
        int m = sc.nextInt();
        System.out.println("Enter " + m + " elements:");
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            s.push(x);
        }
        
        System.out.print("Stack now: ");
        s.display();
        
        System.out.print("How many elements to pop: ");
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            s.pop();
        }
        
        System.out.print("Stack after pop: ");
        s.display();
        
        sc.close();
    }
}
