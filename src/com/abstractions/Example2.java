package com.abstractions;


abstract class Area{
	  public abstract void area();
}


class Circle extends Area{
	double radius;
	public Circle(double radius) {
		this.radius=radius;
	}

	@Override
	public void area() {
     		System.out.println("area of the Circle : "+(Math.PI)*radius*radius);
	}
	
}

class Rectangle extends Area{
	int length;
	int width;
	public Rectangle(int length, int width) {
		this.length=length;
		this.width=width;
	}
	
	public void area() {
		  System.out.println("Area of the Rectangle : "+(length*width));
	}
	
}

public class Example2 {

	public static void main(String[] args) {
		Area a;
		
		a=new Circle(34.0);
		a.area();
		System.out.println("---------------");
		
		a=new Rectangle(3, 4);
		a.area();

	}

}
