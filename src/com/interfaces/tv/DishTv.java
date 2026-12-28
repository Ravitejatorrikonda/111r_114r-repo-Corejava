package com.interfaces.tv;

public class DishTv  implements SmartTv{

	@Override
	public void powerOn() {
		System.out.println("Dish Tv power On");
		
	}

	@Override
	public void powerOf() {
    System.out.println("Dish Tv Power Of");		
	}

	@Override
	public void volumeIncrese(double volumeInc) {
		System.out.println("Dish Tv Volume Increse : "+(SmartTv.volume+volumeInc));
		
	}

	@Override
	public void volumeDecrese(double volumeDec) {
          System.out.println("Dish Tv Volume Decrese : "+(SmartTv.volume-volumeDec));		
	}

}
