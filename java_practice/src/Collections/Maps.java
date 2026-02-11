package Collections;

import java.util.*;

public class Maps {
	public static void main(String[] args) {
		
		Hashtable<Integer, String> hs=new  Hashtable<Integer, String>();
		//Hasmap,treemap,linked hash map are also same
		hs.put(10, "Ramu");
		hs.put(11, "shiva");
		hs.put(12, "nara");
		hs.put(13, "ghana");
		hs.put(14, "vanar");
		System.out.println(hs);
		
		//update
		hs.replace(11, "eshwar");
		hs.replace(15, "arjun");//cant do
		hs.put(12, "narayan");
		hs.putIfAbsent(15, "arjun");
		System.out.println(hs);
		
		//verification
		System.out.println(hs.containsKey(12));
		System.out.println(hs.containsValue("vanar"));
		
		//removing
		System.out.println(hs.remove(12));
		System.out.println(hs.remove(15, "arjun"));
		
		//retreiving
		System.out.println(hs);
		
		System.out.println(hs.get(14));
		
		Set<Integer> keys= hs.keySet();
		for(int key:keys)
		{
			System.out.println(key+">>>>>"+hs.get(key));
		}
		
		Collection<String> val=hs.values();
		for(String s:val)
		{
			System.out.println(s);
		}
		hs.clear();
		System.out.println(hs);
		
	}

}
