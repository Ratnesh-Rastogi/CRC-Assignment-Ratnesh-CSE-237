
//program to Trapping Rain Water Problem
//              Ratnesh Rastogi


import java.util.*;

public class TrappingRainWater {
    static int trap(int[] height) {
        int n = height.length;
        if (n <= 2) return 0;

        int left = 0;
        int right = n - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left <= right) {
            if (height[left] <= height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }

        return water;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();

        int[] height = new int[n];
        System.out.println("Enter " + n + " bar heights:");
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        int ans = trap(height);
        System.out.println("Total trapped water: " + ans);

        sc.close();
    }
}