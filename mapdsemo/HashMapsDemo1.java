package mapdsemo;

import java.util.*;
/**
  *Author :Chirag.Agarwal
  *Date :08-Nov-2025
  *Time :2:34:24 pm
  *Project :CoreJava
*/
public class HashMapsDemo1 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		
		hm.put(111,"John");
		hm.put(112,null);
		hm.put(113,"Handy");
		hm.put(114,"River");
		//hm.put("Jim","River"); shows error
		
		for(Map.Entry m:hm.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
			
		}

	}

}
