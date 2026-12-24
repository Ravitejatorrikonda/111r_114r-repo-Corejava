package com.abstractions2;

public class VehicleMain {

	public static void main(String[] args) {
             
		Vehicle vh;
		
		vh=new Car("Volvo FH", "DEF456", "Volvo",  4, true);
		
		
		vh.startEngine();
		vh.fuelType();
		
		
		System.out.println("----------------");
		
		vh=new Bike("unicorn", "12345", "unicorn", false);
		   vh.startEngine();
		   vh.fuelType();
	}

}
