package com.abstractions2;

public class Truck extends Vehicle{
	int cargoCapacity;

	public Truck(String modelName, String vehicleNumber, String company, int cargoCapacity) {
		super(modelName, vehicleNumber, company);
		this.cargoCapacity = cargoCapacity;
	}

	@Override
	public void startEngine() {
		System.out.println("with heavy-load engine warm-up logic.");
		
	}
	
	@Override
	public void fuelType() {
		System.out.println("Diesel");
	}
	
	

}
