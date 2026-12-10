package com.constructor.chainingg;

class A {
	String str = "this is parent class";

	public void getData() {
		System.out.println(str);
	}

}

class B extends A {
	String str = "this is child class";

	public void getData() {
		
		System.out.println(super.str);
	}
}

public class Example3 {

	public static void main(String[] args) {

		B b = new B();
		b.getData();

	}

}
