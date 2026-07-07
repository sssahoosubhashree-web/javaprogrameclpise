package Mylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;


public class MyStringarray {
	public static void main(String[] args) {
		ArrayList<String> x= new ArrayList<>();
		x.add("pallabi");
		x.add("reema");
		x.add("sarathi");
		x.add("mama");
		System.out.println("iterting over list using loop");
		for(int i=0;i<x.size();i++) {
			System.out.println(x);
		}
		
		System.out.println("using iterator");
		Iterator<String> itr =x.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println();
		System.out.println("using list iterator");
		ListIterator<String> ltr =x.listIterator();
		while(ltr.hasNext()) {
			System.out.println(ltr.next());
		}
		System.out.println();
		System.out.println("Reverse order using list iteration");
		while(ltr.hasPrevious()) {
			System.out.println(ltr.previous());
		}

		
		
	}

}
