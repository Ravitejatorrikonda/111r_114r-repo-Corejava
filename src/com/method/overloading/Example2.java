package com.method.overloading;

public class Example2 {

	public void method(byte a, byte b) {
		System.out.println("int");
	}

	public void method(short a,short b) {
		System.out.println("double");
	}

	public void method(Integer a, Integer b) {
		System.out.println("Integer");
	}

	public static void main(String[] args) {
		Example2 obj = new Example2();
		
		obj.method(30, 20);

	}

}
