package com.constructor.chainingg;

class A {
	String str1 = "this is parent class";

	public void getData() {
		System.out.println(str1);
	}

}

class B extends A {
	String str2 = "this is child class";

	public void getData() {
		
		System.out.println(super.str1);
	}
}

public class Example3 {

	public static void main(String[] args) {

		A a = new B();
		a.getData();

	}

}
