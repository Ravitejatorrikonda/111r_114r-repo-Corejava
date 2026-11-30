package com.blc.elc;

public class Example2 {

	public static void main(String[] args) {
             Example1 obj=new Example1();
             Example2 obj2=new Example2();
            obj.setStId(100);
            obj.setStName("pavan");
            obj.setStAge(34);
            obj.setStLoc("vij");
            
            obj.setSTExample(obj2);
            
            
            System.out.println(obj.getStId());
            System.out.println(obj.getStName());
            System.out.println(obj.getStAge());
            System.out.println(obj.getStLoc());
            System.out.println(obj.getExample());
            
	}

}
