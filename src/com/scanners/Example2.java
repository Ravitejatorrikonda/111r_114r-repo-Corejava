package com.scanners;

import java.util.Scanner;

public class Example2 {

	/**
	 * \
	 * 
	 * admin-> admin1234 login success
	 * 
	 * you have 3 attempts left,2 attemps left o atrempts left
	 * 
	 * try afyer 24 hours latt
	 * 
	 * 
	 */

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int attempts=0;
		
		do {
			
			System.out.println("Enter UserName : ");
			String user=sc.nextLine();
			
			System.out.println("Enter Password : ");
			String password=sc.nextLine();
			
			
			if(user.equals("admin") && password.equals("admin1234")) {
				System.out.println("Login success...");
				break;
			}else {
				attempts++;
				System.out.println("Invalid Credentials, you have "+(3-attempts)+" left");
			}
			
			
		}while(attempts < 3);
		
		
		if(attempts== 3) {
			System.out.println("Pls try after 24 hours latt");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

		sc.close();

	}

}
