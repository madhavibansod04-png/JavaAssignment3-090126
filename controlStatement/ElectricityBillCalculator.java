package controlStatement;

import java.util.Scanner;

public class ElectricityBillCalculator {
	public static void main(String args[]) {
		//Scanner class
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter your units : ");
		int unit = read.nextInt();
		int bill = 0;
		
		//business logic
		if(unit <= 100) {
			bill = 100 * 5;
			System.out.print("Total bill amount : " + bill);
		}else if(unit <= 200) {
			bill = (100 *5) + (100*7);
			System.out.print("Total bill amount : " + bill);
		}else if(unit >200) {
			bill = (100 *5) + (100 * 7) + unit * 10;
			System.out.print("Total bill amount : " + bill);
		}
	}
}
