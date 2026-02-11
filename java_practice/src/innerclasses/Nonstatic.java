package innerclasses;


public class Nonstatic {
	private int a=105;
	public static void main(String[] args) {
		//In1 o1=new Nonstatic().new In1();
	   //o1.show();
		
		In2 o3=new Nonstatic().new In2();	
		o3.display();
		In3 obj=new Nonstatic. In3();
		obj.fun();
		
	}
	public class In1{
		int a=100;
		public void show()
		{
			int a=108;
			In1 o1=new In1();
			System.out.println(a);
			System.out.println(this.a);
			System.out.println(a);
					
		}
	}
	public class In2{
		public void display()
		{
		In1 o2=new Nonstatic().new In1();
		o2.show();
		}
		
	}
	public static class In3{
	public void fun()
	{
		System.out.println("hello");
	}
	}

}
