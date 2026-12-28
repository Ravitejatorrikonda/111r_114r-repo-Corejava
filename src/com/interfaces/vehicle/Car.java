package com.interfaces.vehicle;

public class Car implements Vehicle {

	@Override
	public void startEngine() {
		System.out.println("Car Started");

	}

	@Override
	public void stopEngine() {
		System.out.println("Car Engine stoped");
	}

	@Override
	public void applybreaks() {
   System.out.println("Car stoped...");
	}

}
