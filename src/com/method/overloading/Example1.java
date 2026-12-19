package com.method.overloading;

public class Example1 {
	
	
	public void method(int a,int b) {
		System.out.println("int "+(a+b));
	}
	
	public void method(byte a,byte b) {
		System.out.println("byte "+ (a+b));
	}

	public static void main(String[] args) {
		Example1 obj= new Example1();
		
		byte b=10;
		
		obj.method(b, 30);
     
	}

}
