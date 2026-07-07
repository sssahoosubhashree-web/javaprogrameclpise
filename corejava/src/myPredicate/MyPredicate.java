package myPredicate;

import java.util.function.Predicate;

public class MyPredicate {
	public static void main(String[] args) {
		int[] a = { 1, 23, 10, 12, 52, 14, 15, 67, 45 };
	Predicate<Integer> P1 = num -> num % 2 == 0;
		Predicate<Integer> P2 = num -> num > 15;

		for (int n : a) {
			if (P1.or(P2).test(n)) {
				System.out.println(n);
			}
		}
//	if(P.negate().test(n)) {
//		System.out.println("odd no.is "+n);
//			if(P.test(n)) {
//				System.out.println("even no is "+n);
//			}
//			else {
//				System.out.println("odd no is "+n);

//	String[] a= {"sun","mon","som","sonam"};
//		Predicate<String>  p=str->str.toLowerCase().startsWith("s");
//		for(String n:a) {
//			if(p.test(n))
//			{
//				System.out.println(n);
//			}
	}
}
