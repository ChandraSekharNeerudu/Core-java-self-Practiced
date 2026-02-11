package strings;

public class Stringmethods {
	public static void main(String[] args) {
		
	
	String s1="HELLO";
	String s2="   BRO";
	String s3=s1+s2;       //concat
	System.out.println(s3);
	String s4=s3.toLowerCase();// modification
	String a=s2.trim();
	System.out.println(a);
	//String s5=s3.toUpperCase(null);
	System.out.println(s4);
	
	
	//searching 
	System.out.println(s3.contains("BRO"));
	System.out.println(s3.charAt(9)); //finging char
	System.out.println(s3.indexOf('B')); //find char index
	String s5="hello bro hello bro";
	String s6="   bro";
	System.out.println(s5.substring(10,18));
	System.out.println(s5.substring(10,19));
	
	System.out.println(s5.substring(10));
	
	//comparison
	System.out.println(s2.equals(s6));
	System.out.println(s2.equalsIgnoreCase(s6));
	System.out.println(s2.equals("   BRO"));
	

	String s8 =s1.repeat(5);
	System.out.println(s8);
	
	String s9=String.join("-",s1,s2,s3);
	System.out.println(s9);
	
	//insertion
	StringBuilder sb=new StringBuilder("hello world");
	sb.insert(6, "Beautiful ");
	System.out.println(sb);
	}
	

}
