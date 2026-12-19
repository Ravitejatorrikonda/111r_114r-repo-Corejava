package com.method.overloading;


class A{
	
}
class B extends A{
	
}

public class Example4 {
	
	public void method(A a) {
		System.out.println("parent");
	}
	public void method(B b) {
		System.out.println("child");
	}

	public static void main(String[] args) {
             Example4 obj=new Example4();
             obj.method(null);
		
	}

}
