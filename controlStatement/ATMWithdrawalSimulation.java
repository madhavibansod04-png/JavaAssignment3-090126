package controlStatement;

import java.util.Scanner;

public class ATMWithdrawalSimulation {
	public static void main(String args[]) {
		//scanner class
		Scanner read = new Scanner(System.in);
		
		//to read users balance
		System.out.print("Enter your Balance : ");
		int balance = read.nextInt();
		
		//to read users withdrawl amount
		System.out.print("Enter your Withdrawl amount : ");
		int amount = read.nextInt();
		
		//bussiness logic --using nested if
		if(amount %100 == 0) {
			if(balance >= amount) {
				System.out.println("WITHDRAWL SUCCESSFUL");
			}else{
				System.out.println("INSUFICENT BALANCE");
			}
		}else {
			System.out.println("INVALID AMOUNT");
		}
	}
}
