package Mylist;
import java.util.ArrayList;
	


public class MyArraylist {
	

	public static void main(String[] args) {
		/*
		 * Arraylist is backend by array. Arraylist is dynamic. it allows duplicates. it
		 * allows hetrogeneous type data. it allows null values.
		 */
		
		ArrayList <Integer>a1 = new ArrayList<>();
	a1.add(10);//a1.add(new Integer(10));//auto boxing
		a1.add(20);
		a1.add(30);
		System.out.println(a1);
		
		a1.add(40);
		a1.add(50);
		System.out.println(a1);
		
//		a1.add("Rooman");
		a1.add(null);
		a1.add(null);
		a1.add(30);
		a1.add(40);
		System.out.println(a1);
		System.out.println();
		System.out.println("Iterating over list using for");
		for(int i=0;i<a1.size();i++)
		{
			System.out.println(a1.get(i));
		}
		System.out.println();
		System.out.println();
		System.out.println("iterating over list using foreach");
		for(Object o:a1)
		{
			System.out.println(o);
		}
	}
}


