package controlStatement;

import java.util.Scanner;

public class OfficeEntryEligiblity {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter your arival time : ");
		int time = read.nextInt();
		
		if(time <= 9) {
			System.out.println("ALLOWED!");
		}else {
			System.out.println("LATE ENTRY!");
		}
	}
}
