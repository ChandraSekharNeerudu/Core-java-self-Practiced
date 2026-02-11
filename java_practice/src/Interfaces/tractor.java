package Interfaces;

public class tractor implements WithDefault  {

	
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
	@Override 
	public void  speed() {
		System.out.println("100 km");
	} 
  public static void main(String[] args) {
	 tractor obj=new tractor();
	 obj.speed();
}
	
}
