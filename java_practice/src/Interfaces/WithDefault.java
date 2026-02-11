package Interfaces;

public interface WithDefault {
	default  void speed() {
		System.out.println("120 km");
	}
	 void wheel();
	 void milage();
	 void gears();
	 static void engine()
	 {
		 System.out.println("it is neccessary");
	 }

}
