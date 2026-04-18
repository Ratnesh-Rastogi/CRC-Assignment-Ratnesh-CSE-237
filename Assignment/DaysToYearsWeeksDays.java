
// Program to  Convert days into years, weeks, and days.


import java.util.*;

public class DaysToYearsWeeksDays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int totalDays = sc.nextInt();

        int years = totalDays / 365;
        int remainingDays = totalDays % 365;
        int weeks = remainingDays / 7;
        int days = remainingDays % 7;

        System.out.println("\nYears: " + years);
        System.out.println("Weeks: " + weeks);
        System.out.println("Days:  " + days);

        sc.close();

	}

}
