package com.interfaces.vehicle;

public class Bike implements Vehicle {

	@Override
	public void startEngine() {
		System.out.println("Bike Started");

	}

	@Override
	public void stopEngine() {
		System.out.println("Bike Engine stoped");
	}

	@Override
	public void applybreaks() {
   System.out.println("Bike stoped...");
	}

}
