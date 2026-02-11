package Interfaces;

public class Bus  implements Vehicles {

	public void speed() {
		System.out.println(" 120 kmph");
	}

	@Override
	public void wheel() {
		System.out.println(" 4 wheelars");
		
		
	}

	@Override
	public void milage() {
		System.out.println(" 40 km");
		
		
	}

	@Override
	public void gears() {
		
		System.out.println("5 gears");
		
	}
	public void model() {
		System.out.println("2023 model");
	}

}
