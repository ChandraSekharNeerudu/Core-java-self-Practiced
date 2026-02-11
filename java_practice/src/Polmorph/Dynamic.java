package Polmorph;

public class Dynamic extends MethodDispatch  {
	public void show2()
	{
		System.out.println("child  show ");
		super.show1();
	}
	public static void main(String[] args) {
		
		MethodDispatch obj1=new MethodDispatch();
		obj1.show1();
		//MethodDispatch obj2=new Dynamic();
		//obj2.show();
		obj1=new Dynamic();
		obj1.show1();
		//obj1.show2();
		//super.show();
		
	}
	

}

