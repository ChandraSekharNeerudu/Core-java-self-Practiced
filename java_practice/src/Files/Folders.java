package Files;

import java.io.File;

public class Folders {
	public static void main(String[] args) {
		File f=new File("D:\\sample");
		System.out.println(f.mkdir());
		File f2=new File("D:\\hii\\hello");
		System.out.println(f2.mkdirs());
		f.delete();
		f2.delete();
	}

}
