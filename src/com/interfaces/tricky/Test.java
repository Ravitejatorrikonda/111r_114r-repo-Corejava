package com.interfaces.tricky;

interface A{
	void getData();//
	
}
interface B{

public abstract	boolean isEven(int i);
	
}

class C implements A,B{
	@Override
	public void getData() {
		System.out.println("this is child class impli");
	}
	
	@Override
	public boolean isEven(int i) {
		return i%2==0;
	}
	
}


public class Test {

	public static void main(String[] args) {
                C c=new C();
                
                A a=c;
                c.getData();
                
                B b=c;
                System.out.println(b.isEven(2));
                 
	}

}
