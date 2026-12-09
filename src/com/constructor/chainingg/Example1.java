package com.constructor.chainingg;

public class Example1 {
	
	public Example1() {
		this(10,20);
		System.out.println("this is default constructor...");
		
	}
	
	public Example1(int a,int b) {
		System.out.println(a+b);
	}

	public static void main(String[] args) {
         
		new Example1();
		
	}

}
