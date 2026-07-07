package Mylist;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class MyArrayList2 {
	public static void main(String[] args) {
		ArrayList<Integer> a1= new ArrayList<>();
		a1.add(10);
		a1.add(20);
		a1.add(30);
//		System.out.println(a1);
//	a1.add("odisha");
		a1.add(40);
		a1.add(50);
		a1.add(60);
		a1.add(70);
		a1.add(80);
		a1.add(90);
		a1.add(100);
System.out.println(a1);
System.out.println();
System.out.println("Looping over using foreach loop");
 for(Integer a:a1) {
	 System.out.println(a);
 }
 System.out.println();
System.out.println("using iterator");
Iterator<Integer> itr =a1.iterator();
while(itr.hasNext())
{
	System.out.println(itr.next());
}
System.out.println();
System.out.println("using list iterator");
ListIterator<Integer> ltr =a1.listIterator(a1.size());
//while(ltr.hasNext()) {
//	System.out.println(ltr.next());
//}
System.out.println();
System.out.println("using list iterator in reverse order");
while(ltr.hasPrevious()) {
	System.out.println(ltr.previous());
}
	}
}	
