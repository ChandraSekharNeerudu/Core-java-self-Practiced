package Interfaces;

public class Bike implements WithDefault  {

	
	@Override
	public void gears() {
		System.out.println("4 gears");
		
	}
	
	@Override
	public void wheel() {
		System.out.println(" 2 wheelars");
		
		
	}

	@Override
	public void milage() {
		System.out.println(" 80 km");
		
		
	}
	public static void main(String[] args) {
		Bike obj=new Bike();
		obj.speed();
		WithDefault.engine();
		
		
	}

}
