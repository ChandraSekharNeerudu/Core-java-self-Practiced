package Casting;

public class Down extends Up {
	public void show2()
	{
		System.out.println("B class");
	}
	public static void main(String[] args) {
		//Down obj1=new Down(); obj1.show1();obj1.show2();
		
		Up obj1=new Down();//up casting
		obj1.show1();
		
		Down obj2=(Down) obj1;//Down casting
		obj2.show2();
		
		//double a=20.5;  //explicit convertion
        int b=(int) 's';
        System.out.println(b);
		
	}


}
