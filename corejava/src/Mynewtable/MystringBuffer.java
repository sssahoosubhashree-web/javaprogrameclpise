package Mynewtable;

public class MystringBuffer {
public static void main(String[] args) {
	StringBuffer sb=new StringBuffer();
	System.out.println(sb.capacity());
	System.out.println(sb.append("JAVA"));
	System.out.println(sb.append("javascript"));
	System.out.println(sb.capacity());
	System.out.println(sb.append("jamesgosling"));
	System.out.println(sb.capacity());
	sb.trimToSize();
	System.out.println(sb.capacity());

	
}
}
