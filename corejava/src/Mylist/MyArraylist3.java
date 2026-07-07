package Mylist;
import java.util.ArrayList;
public class MyArraylist3 {
public static void main(String[] args) {
	ArrayList<Integer>a1 = new ArrayList<>(5);
	a1.add(10);
	a1.add(20);
	a1.add(30);
	a1.add(40);
	a1.add(50);
	a1.add(60);
	a1.add(70);
	a1.add(80);
	a1.add(90);
	a1.add(100);
	a1.add(110);
	a1.trimToSize();
	System.out.println(a1);
	
}
}
