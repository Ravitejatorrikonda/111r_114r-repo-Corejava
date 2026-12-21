package com.method.overridingg;


class A{
	public void getdata(String str) {
		System.out.println(str);
	}
}

class B extends A{
	@Override
	public void getdata(String str) {
		System.out.println(str);
	}
}

public class Example3 {

	public static void main(String[] args) {
		A a=new B();
	

	}

}
