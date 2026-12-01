package com.banks;

public class BankApplication {
	String name;
	String adress;
	long phonenum;
	double balance;

	public BankApplication(String name, String adress, long phonenum, double balance) {
		this.name = name;
		this.adress = adress;
		this.phonenum = phonenum;
		this.balance = balance;
		System.out.println("Account Created Successfully");
	}

	public void deposit(double amount) {
		if (amount > 0) {
         this.balance=balance+amount;
         System.out.println("deposit success with amount of : "+ amount);
		}else {
			System.out.println("Invalid ammount...");
		}

	}
		public void withdraw(double amount) {
			if(amount > 0 && (amount <= balance)) {
				this.balance=balance-amount;
				System.out.println("Withdraw success with amount of : "+ amount);
				System.out.println("remaing balance  : "+ this.balance);
			}else {
				System.out.println("insufficent balance....");
			}
		}
		
		
		public void showBalance() {
			System.out.println("Current balance  : "+this.balance);
		}
		
	
}
