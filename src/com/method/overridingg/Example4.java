package com.method.overridingg;


class Animal{
	public void makeSound() {
		System.out.println("Animal making sound");
	}
	
}
class Dog extends Animal{
	@Override
	public void makeSound() {
		System.out.println("Bow BOW");
	}
}

public class Example4 {

	public static void main(String[] args) {

		Animal a=new Dog();
		a.makeSound();
	}

}
