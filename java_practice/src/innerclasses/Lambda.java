package innerclasses;

public class Lambda {
	public static void main(String[] args) {
		car o1=()->{System.out.println("bmw");};
		o1.model();
		//OR//
		car o2=()-> System.out.println("bmw");
		o1.model();
		
		
		bike b1=(s,m) -> System.out.println("speed and model is:" +s +  " , "  + m);
		b1.yamaha(120, "x-50");
		
		royal r2=() -> 100;
		System.out.println(r2.speed());
		
	}

}

@FunctionalInterface
interface royal{
	public int speed();
}

@FunctionalInterface
interface car{
	public void model();
}
@FunctionalInterface
	interface bike{
	public void yamaha(int speed,String model);
}
