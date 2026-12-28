package com.interfaces.tv;

public class TvMain {

	public static void main(String[] args) {
             SmartTv tv;
             
             tv=new DishTv();
             
             tv.powerOn();
             tv.powerOf();
             tv.volumeIncrese(34);
             tv.volumeDecrese(43);
             
             
             
             /**
              * 
              * Write a java program to find the discount of an each payment
              * 
              * 
              * Take a Interface called Payement
              * 
              *     Pay(double amount);(abstract method)
              *     
              *     
              *     child classess:-
              *     ============
              *        CreditCard->    2% discount
              *        UPI->Payment success(No offer applied)
              *        Cash->Payment success(No offer applied)
              *        
              * 
              * 
              * 
              */
	}

}
