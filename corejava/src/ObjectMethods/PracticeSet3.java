package ObjectMethods;
import java.util.ArrayList;
import java.util.ListIterator;

public class PracticeSet3 {

	public static void main(String[] args) {
		ArrayList<String> ll=new ArrayList<>(16);
		ll.add("Black");
		ll.add("White");
		ll.add("Red");
		System.out.println(ll);
		System.out.println("using foreach loop");
		for( String a:ll) {
			System.out.println(a);
		}
		ListIterator<String> ltr=ll.listIterator(ll.size());
		while(ltr.hasPrevious()){
			System.out.println(ltr.previous());
		}
	}

}


