package Collections;

import java.util.Stack;

public class Stk {
	public static void main(String[] args) {
		
		Stack S=new Stack();
	
		S.push("raju");
		S.push("sai");
		S.push("venu");
		S.push("rao");
		S.push("kaav");
		System.out.println(S);
		
		System.out.println(S.pop());
		
		System.out.println(S.contains("raju"));
		
		System.out.println(S.peek());
		
		System.out.println(S.search("rao"));
		
		
	}

}
