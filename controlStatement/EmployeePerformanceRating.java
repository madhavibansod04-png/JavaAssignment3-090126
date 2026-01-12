package controlStatement;

import java.util.Scanner;

public class EmployeePerformanceRating {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Integer score 0-100 : ");
		//user input
		int score = read.nextInt();
		
		//Bussiness logic
		if(score >= 75) {
			System.out.println("EXELLENT");
		}else if(score > 50 && score <= 74) {
			System.out.println("GOOD");
		}else {
			System.out.println("NEED IMPROVEMENT");
		}
	}
}
