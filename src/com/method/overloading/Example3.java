package com.method.overloading;




public class Example3 {
	
	public void x(String str) {
		System.out.println(str);
	}
	public void x(Example3 obj) {
		System.out.println(obj);
	}

	public static void main(String[] args) {
	    Example3 obj=new Example3();
//	       obj.x(null); 

	}

}
