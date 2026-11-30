package com.blc.elc;

public class Example1 {
	
	private int stId;
	private	String stName;
	private	int stAge;
	private	String stLoc;
	Example2 obj;
	
	//setters
	
	public void setStId(int stId) {
		this.stId=stId;
	}
	
	public void setStName(String stName) {
		this.stName=stName;
	}
	
	public void setStAge(int stAge) {
		this.stAge=stAge;
	}
	
	public void setStLoc(String stLoc) {
		this.stLoc=stLoc;
	}
	
	public void setSTExample(Example2 obj) {
		this.obj=obj;
	}
	
	//getters
	
	public int getStId() {
		return stId;
	}
	public String getStName() {
		return stName;
	}
	public int getStAge() {
		return stAge;
	}
	public String getStLoc() {
		return stLoc;
	}
	
	public Example2 getExample() {
		return obj;
	}
	

}
