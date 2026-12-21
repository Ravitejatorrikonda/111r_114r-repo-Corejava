package com.method.overridingg;


class X{
	
	public Integer getdata(String str) {
		return 34;
	}
	
}

class Y extends X{
	@Override
	public Integer getdata(String str) {
		return 43;
	}
}

public class Example2 {

	public static void main(String[] args) {
	    X x=new X();
	    
	     x.getdata("hello");

	}

}
