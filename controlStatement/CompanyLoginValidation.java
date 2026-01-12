package controlStatement;

import java.util.Scanner;

public class CompanyLoginValidation {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter Login Password : ");
		int enterPassword = read.nextInt();
		int correctPassword = 1234;
		boolean isSuccess = false;
		
		//business logic --loop for maximum attempt
		for(int attempt = 1; attempt >=3; attempt ++) {
//			int enterPassword = read.nextInt();
			
			//check the password
			if(enterPassword == correctPassword) {
				System.out.println("LOGIN SUCCESSFUL!");
				isSuccess = true;
				break;
			}else {
				System.out.println("INCORRECE PASSWORD TRY AGAIN!");
				break;
			}
		}
		
		
	}
}
