package com.interfaces.tricky;

interface Vehicle {
	void start();

	void stop();
	
	public default void digitalMeter() {
		
	}
}

class Bike implements Vehicle {
	
	@Override
	public void digitalMeter() {
		System.out.println("digital meter addeddd.....");
	}

	@Override
	public void start() {
		System.out.println("Bike Started...");
	}

	@Override
	public void stop() {
		System.out.println("Bike Stoped");
	}

}

class Car implements Vehicle {

	@Override
	public void start() {
		System.out.println("Car started engine..");
	}

	@Override
	public void stop() {
		System.out.println("Car stoped engine...");
	}

}

class Truck implements Vehicle {

	@Override
	public void start() {
		System.out.println("Truck started Engine");
	}

	@Override
	public void stop() {
		System.out.println("Truck stoped Engine");
	}

}

public class Test4 {

	public static void main(String[] args) {
         Vehicle vh;
         
         vh=new Bike();
         vh.start();
         vh.stop();
         vh.digitalMeter();
	}

}
