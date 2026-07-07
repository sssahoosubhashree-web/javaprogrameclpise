package Mystringpack;

public class Mystring2 {
	public static void main(String[] args) {
		//int a=10;//integer literal
		//float b=10.0f;//float literal
		String S1= new String("Rooman");
      	String S2= new String("Rooman");
		String S3="Rooman";
		String S4="Rooman";
		
		System.out.println(S1 == S2);//referential check
		System.out.println(S2 == S3);
		System.out.println(S3 == S4);
		System.out.println(S1 == S4);
	}

}
