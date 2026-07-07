package com.map;

import java.util.Set;
import java.util.TreeMap;
import java.util.Collection;
import java.util.Map.Entry;

public class MyTreeMap {

	public static void main(String[] args) {
		TreeMap<String, String> hs = new TreeMap<String, String>();
		hs.put("FirstName", "subha");
		hs.put("LastName", "sahoo");
		hs.put("Age", "22");
		hs.put("email", "subha@gmail.com");
		hs.put("gender", "female");
		hs.put("pass", "subha@123");
//	System.out.println(hs);
		
	/*
	 * System.out.println(hs.get("FirstName"));
	 * System.out.println(hs.get("LastName")); System.out.println(hs.get("Age"));
	 * System.out.println(hs.get("email")); System.out.println(hs.get("pass"));
	 * System.out.println(hs.get("gender"));
	 */		 
		
		
		Set<String> keyset = hs.keySet();
		for (String p : keyset) {
			System.out.println(p);
		}
		System.out.println();
		Collection<String> values = hs.values();
		for (String m : values) {
			System.out.println(m);
		}

		System.out.println();
		System.out.println("EntrySet");
		Set<Entry<String, String>> entrySet = hs.entrySet();
		for (Entry<String, String> es : entrySet) {
			System.out.println(es);
		}

	}
}


	




	
