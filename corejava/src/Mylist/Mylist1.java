package Mylist;
import java.util.ArrayList;
import java.util.ListIterator;

public class Mylist1 {
	public static void main(String[] args) {
		ArrayList<String>list = new ArrayList<>(16);
		list.add("green");
		list.add("red");
		list.add("blue");
		list.add("pink");
		for( String a:list) {
			System.out.println(a);
		}
		ListIterator<String>ltr=list.listIterator(list.size());
		while(ltr.hasPrevious())
		{
			System.out.println(ltr.previous());
		}
		
	}

}
