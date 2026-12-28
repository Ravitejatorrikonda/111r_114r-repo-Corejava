package com.interfaces.vehicle;

public class VehicleMain {

	public static void main(String[] args) {
		Vehicle vh;
		
		vh=new Car();
		
		vh.startEngine();
		vh.stopEngine();
		vh.applybreaks();
		
	}

}
