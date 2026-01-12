package controlStatement;

import java.util.Scanner;

public class EvenNumbersRange {
	public static void main(String args[]) {
		//scanner class
		Scanner read = new Scanner(System.in);
		
		//user input
		System.out.print("Enter an integer for Even Number Range : ");
		int n = read.nextInt();
		
		//business logic
		for(int i =2; i <= n; i += 2) {
			System.out.print(i + " ");
		}
	}
}
