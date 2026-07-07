package Mylist;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class MyLinkedList {

	public static void main(String[] args) {
		LinkedList<Integer> ll=new LinkedList<>();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		ll.add(60);
		ll.add(70);
		ll.add(80);
		ll.add(90);
		ll.add(100);
		ll.add(110);
		ll.add(120);
		System.out.println(ll);
		System.out.println();
		System.out.println("using for loop");
		for(int i=0;i<ll.size();i++) {
			System.out.println(ll.get(i));
		}
		System.out.println();
		System.out.println("using foreach loop");
		for(Integer s:ll) {
		System.out.println(s);
		}
		System.out.println();
		System.out.println("using Iterator");
		Iterator<Integer> itr=ll.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println();
		System.out.println("using ListIterator");
		ListIterator<Integer> ltr=ll.listIterator();
		while(ltr.hasNext()) {
			System.out.println(ltr.next());
		}
		System.out.println();
		System.out.println("Reverse orderusing ListIterator");
		while(ltr.hasPrevious()) {
			System.out.println(ltr.previous());
		}

	}

}