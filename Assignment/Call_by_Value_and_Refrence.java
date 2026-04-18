
// Program to Call by Value vs. Call by Reference demonstration.
//             Ratnesh Rastogi


public class Call_by_Value_and_Refrence {
	
	static void integer(int x) {
        x = 100;
    }
    
    static void array(int[] arr) {
        arr[0] = 100;
    }
    
    public static void main(String[] args) {
        int num = 10;
        int[] arr = {10};
        
        System.out.println("Before: " + num);
        integer(num);
        System.out.println("After: " + num);
        
        System.out.println("Before: " + arr[0]);
        array(arr);
        System.out.println("After: " + arr[0]);
    }
}


