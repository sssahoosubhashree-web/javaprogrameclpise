package MyFunInterface;

import java.util.function.Function;

public class Myfunction {
public static void main(String[] args) {
//	Function<String,Integer>f1=(s1)->s1.length();
//	int len=f1.apply("Rooman");
//	System.out.println(len);
//	Function<String,String> f2=s1->s1.replaceAll("","");
//	String s=f2.apply("The Rooman tech private ltd");
//	System.out.println(s);
	Function<String,Boolean>f3=(s2)->s2.length()>8;
	boolean op=f3.apply("RooamnBput");
	System.out.println(op);	
}
}
