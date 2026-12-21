package com.method.overridingg;


class Parent{
	
	public void sleeping() {
		System.out.println("parent sleeping at 10.00pm");
	}
	
	public void eating() {
		System.out.println("parents eating edly");
	}
	
}

class Child extends Parent{
	public void sleeping() {
		System.out.println("child sleeping at 2.00 am");
	}
	
	public void eating() {
		System.out.println("child eating fastfoods");
	}
	
}


public class Example1 {

	public static void main(String[] args) {
		
		
		Parent p=new Parent();
		p.sleeping();
		p.eating();
		
		
//		Parent p=new Parent();
//		p.sleeping();
//		p.eating();

	}

}
