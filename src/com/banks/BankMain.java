package com.banks;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Customer name : ");
		String cName=sc.nextLine();
		
		System.out.println("Enter Customer adress : ");
		String cAdress=sc.nextLine();
		
		System.out.println("Enter Customer PhioneNum : ");
		long num=sc.nextLong();
		
		System.out.println("ENter balance : ");
		double balance=sc.nextDouble();
		
		
		BankApplication bnk=new BankApplication(cName, cAdress, num, balance);
		
		
		
		boolean status=true;
		
		while(status) {
			
			
			System.out.println("---Select Option Below--------");
			System.out.println("1. withdraw");
			System.out.println("2. deposit");
			System.out.println("3. showbalance");
			System.out.println("4. Exist");
			
			int options=sc.nextInt();
			
			
			switch (options) {
			case 1:System.out.println("Enter withdraw amount : ");
			       double amount=sc.nextDouble();
			       bnk.withdraw(amount);
			       break;
			case 2:System.out.println("Enter deposit amount : ");
			       double amounts=sc.nextDouble();
			       bnk.deposit(amounts);
			       break;
			case 3:  bnk.showBalance();break;
			case 4: System.out.println("Thank You !");
			          status=false;
			          break;

			default:System.out.println("Invalid option");
				break;
			}
			
			
		}
		
		
		
		
		
		sc.close();
		
	}

}
