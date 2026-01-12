package controlStatement;

import java.util.Scanner;

public class DayTypeIdentifier {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter the day:");
		int choice = read.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("MONDAY -> WORKING DAY");
			break;
		case 2:
			System.out.println("TUESDAY -> WORKING DAY");
			break;
		case 3:
			System.out.println("WEDNESDAY -> WORKING DAY");
			break;
		case 4:
			System.out.println("THRUSDAY -> WORKING DAY");
			break;
		case 5:
			System.out.println("FRIDAY -> WORKING DAY");
			break;
		case 6:
			System.out.println("SATURDAY -> WEEKEND");
			break;
		case 7:
			System.out.println("SUNDAY -> WEEKEND");
			break;
		default:
		System.out.println("NOT A DAY");
		}
	}
}
