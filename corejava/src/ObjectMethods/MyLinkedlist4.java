package ObjectMethods;
import java.util.LinkedList;

public class MyLinkedlist4 {

	public static void main(String[] args) {
		LinkedList<Integer> lk = new LinkedList<>();
		lk.push(1000);
		lk.push(2000);
		lk.push(3000);
		lk.push(4000);
		lk.push(5000);
		System.out.println(lk);
		System.out.println(lk.pop());
		System.out.println();
//		for(Integer a:lk) {
//			System.out.println(a);
//		}
		int n=lk.size()-2;
		while(n>=0) {
			System.out.println(lk.pop());
			n--;
		}

	}

}


