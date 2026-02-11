package methods;

//import Hello.MyObject;

public class Objectpassing {
	 public static void main(String[] args) {
	        int a = 10;
	        changePrimitive(a);
	        System.out.println("After changePrimitive: " + a); // Output: 10 (original 'a' is unchanged)

	        MyObject obj = new MyObject("Initial");
	        changeObject(obj);
	        System.out.println("After changeObject: " + obj.name); // Output: Modified (original object's state changed)

	        reassignObject(obj);
	        System.out.println("After reassignObject: " + obj.name); // Output: Modified (original reference still points to 'Modified')
	    }

	    public static void changePrimitive(int value) {
	        value = 20; // This changes only the copy of 'a'
	    }

	    public static void changeObject(MyObject object) {
	        object.name = "Modified"; // Modifies the object pointed to by the reference
	    }

	    public static void reassignObject(MyObject object) {
	        object = new MyObject("New Object"); // 'object' now points to a new object, but original 'obj' outside is unaffected
	    }
	}

	class MyObject {
	    String name;
	    public MyObject(String name) {
	        this.name = name;
	    }

}
