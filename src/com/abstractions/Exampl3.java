package com.abstractions;

class A{
	
}
class B extends A{
	
}


class Parent{
	
	public A getData() {
		
		return new A();
	}
	
}

class Child extends Parent{
    @Override
	public B getData() {
		return new B();
	}
}



public class Exampl3 {

	public static void main(String[] args) {
		

	}

}
