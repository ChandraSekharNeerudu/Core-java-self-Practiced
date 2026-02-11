package practice;

public class thiskey {
	int age=25;
	public void setage(int age)
	{
		//age =age;
		this.age =age;
	}
	public int getage()
	{
		return age;
	}
	public static void main(String[] args) {
		thiskey obj=new thiskey();
		obj.setage(30);
		System.out.println(obj.getage());
		obj.setage(35);
		System.out.println(obj.getage());
		obj.setage(40);
		System.out.println(obj.getage());
		thiskey obj1=new thiskey();
		System.out.println(obj1.getage());
	}

}
