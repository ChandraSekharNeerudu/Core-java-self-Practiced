package Interfaces;

public class Bikerider {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Pulsar obj1=new Pulsar();
		Vehicles obj1=new Pulsar();//to get more abstraction
		Enfield obj2=new Enfield();
		obj1.gears();
		obj1.speed();
		obj2.milage();
		obj2.wheel();

	}

}
