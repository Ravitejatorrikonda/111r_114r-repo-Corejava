package com.interfaces.tricky;

interface A1 {
	public static void getData() {
		System.out.println("this is cparent class static method");
	}
}

class B1 implements A1 {

	public static void getData() {
		A1.getData();
		System.out.println("this is child class static method");
	}
}

public class Test2 {

	public static void main(String[] args) {
	
		B1.getData();
	}

}
