package com.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class MyHashMap {

	public static void main(String[] args) {
		HashMap<String, String> hs = new HashMap<String, String>();
		hs.put("FirstName", "subha");
		hs.put("LastName", "sahoo");
		hs.put("Age", "22");
		hs.put("email", "subha@gmail.com");
		hs.put("gender", "female");
		hs.put("pass", "subha@123");

		/*
		 * System.out.println(hs.get("FirstName"));
		 * System.out.println(hs.get("LastName")); System.out.println(hs.get("Age"));
		 * System.out.println(hs.get("email")); System.out.println(hs.get("gender"));
		 * System.out.println(hs.get("pass"));
		 */

		Set<String> keyset = hs.keySet();
		for (String z : keyset) {
			System.out.println(z);
		}

		Collection<String> values = hs.values();
		for (String n : values) {
			System.out.println(n);
		}

		System.out.println();
		System.out.println("EntrySet");
		Set<Entry<String, String>> entrySet = hs.entrySet();
		for (Entry<String, String> es : entrySet) {
			System.out.println(es);
		}

	}
}
