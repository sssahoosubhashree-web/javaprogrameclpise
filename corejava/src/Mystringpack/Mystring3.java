package Mystringpack;

public class Mystring3 {

		public static void main(String[] args) {
			String S3=new String("rooman");
			String S1= new String("Rooman");
	      	String S2= new String("Rooman");
			
			
			System.out.println(S1 == S2);
			System.out.println(S1.equals(S2));
			System.out.println(S1.equals(S3));
			System.out.println(S1.equalsIgnoreCase(S3));
			
		}

	}


