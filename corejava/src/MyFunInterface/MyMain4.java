package MyFunInterface;
interface opns2{
	int square(int a);
}

public class MyMain4 {

	public static void main(String[] args) {
		
//	    opns2 m=(int a)->a*a;
//		int res=m.square(8);
//		System.out.println(res);
		
		
		/*
		 * opns2 m=a->{ 
		 * int res=a*a; System.out.println(res); };
		 */
		
	opns2 m=a->a*a;
	int res=m.square(12);
	System.out.println(res);

	}

}
