package controlStatement;

import java.util.Scanner;

public class PasswordLengthCheck {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter your password:");
		String passw = read.nextLine();
		
		if(passw.length() >= 8) {
			System.out.println("STRONG PASSWORD");
		}else {
			System.out.println("WEEK PASSWORD");
		}
	}
}
