package com.constructor.chainingg;




//class X{
//	
//	public X(int a) {
//	
//		System.out.println("this is  x constr");
//	}
//	
//	public X() {
//		
//		System.out.println("this is default ");
//	}
//}
//
//class Y extends X{
//	public Y() {
//		
//		
//		System.out.println("this is Y constr...");
//	}
//	
//	public Y(String str) {
//		System.out.println(str);
//	}
//}






//class X{
//	
//	int a;//=34;
//	
//	public X(int a) {
//		this.a=a;
//		System.out.println("X constru");
//	}
//	
//}
//
//class Y extends X{
//	public Y(int a) {
//		super(a);
//		System.out.println("y constr");
//	}
//}

//class Z extends Y{
//	
//	public Z(int a) {
//		super(a);
//		System.out.println("z constru");
//	}
//}



class Cycle{
	String tyers;
	String handile;
	String brake;
	
	public Cycle(String tyres,String handile,String brake) {
		this.tyers=tyres;
		this.handile=handile;
		this.brake=brake;
		System.out.println("Cycle Object created....");
		
	}
	
	
	public void movingSpeed() {
		System.err.println("cycle moving speed with 10km/h");
	}
	
}


class Bike extends Cycle{
	
	String engine;
	String light;
	
	
	public Bike(String tyers,String handile,String brake,String engine,String light) {
		super(tyers,handile,brake);
		this.engine=engine;
		this.light=light;
		System.out.println("Bike object create...");
	}
	
}







public class Example2 {

	public static void main(String[] args) {
		  new Bike("MRF","hero","disc","bs4","led");
	}

}
