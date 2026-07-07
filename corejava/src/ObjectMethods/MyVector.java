package ObjectMethods;

import java.util.Enumeration;
import java.util.Vector;

public class MyVector {

	public static void main(String[] args) {
		Vector<Integer> v1 = new Vector<>();
		v1.add(1000);
		v1.add(2000);
		v1.add(3000);
		v1.add(3000);
		v1.add(100);
		v1.add(4000);
		v1.add(5000);
		v1.add(6000);
		v1.add(null);
		v1.add(null);
		v1.add(null);
		System.out.println(v1);
		System.out.println();
		Enumeration<Integer> ele = v1.elements();
		while(ele.hasMoreElements()) {
			System.out.println(ele.nextElement());
	}
	}

}