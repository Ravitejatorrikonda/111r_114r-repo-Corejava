package com.abstractions;



abstract class  Animals{
	    public abstract void makingSound();
}

class Dog extends Animals{

	@Override
	public void makingSound() {
		// TODO Auto-generated method stub
		
	}
	
}

public class Example1 {

	public static void main(String[] args) {
		
		Animals a=new Dog();
		a.makingSound();
		
		

	}

}
