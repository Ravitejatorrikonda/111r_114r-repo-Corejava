package com.interfaces.tricky;

interface X1 {
	public default void printer() {
		System.out.println("this is 1st parent default method");
	}
}


class Y1 implements X1{
	public void print() {
		
		System.out.println("this is child class method");
	}

	
}

public class Test5 {

	public static void main(String[] args) {
		Y1 y = new Y1();
		y.print();
		
	}

}
