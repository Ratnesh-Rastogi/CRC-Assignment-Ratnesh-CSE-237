
// Program to Check for balanced parentheses using a Stack
//             Ratnesh Rastogi

import java.util.*;

class CharStack {
    char[] a;
    int top;

    CharStack(int n) {
        a = new char[n];
        top = -1;
    }

    void push(char x) {
        if (top == a.length - 1) return;
        a[++top] = x;
    }

    char pop() {
        if (top == -1) return '#';
        return a[top--];
    }

    boolean isEmpty() {
        return top == -1;
    }
}

public class BalancedParentheses {
    static boolean isBalanced(String expr) {
        CharStack st = new CharStack(expr.length());

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                if (st.isEmpty()) {
                    return false;
                }
                st.pop();
            }
        }

        return st.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expr = sc.nextLine();

        if (isBalanced(expr)) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }

        sc.close();
    }
}