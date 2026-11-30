package com.scanners;

import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
                  
		Scanner sc=new Scanner(System.in);
		
		System.out.println("ENter User Age : ");
		int age=sc.nextInt();
		
		sc.nextLine();
		
		
		System.out.println("ENter Gender : ");
	     String gender=sc.nextLine();
	     
	     
	     if(age> 23 && gender.equals("Male")  ||  (age > 18 && gender.equals("Female"))) {
	    	 System.out.println("Eligibel for voting...");
	     }else {
	    	 System.out.println("not eligible for voting...");
	     }
		
		
		
		sc.close();
	}

}
