package MyFunInterface;

interface opns1{
	int add(int a,int b);
}
public class MyMain2 {
	public static void main(String[] args) {
		/*
		 * opns1 m1=(int a,int b)-> { int c=a+b; return c; };
		 */	
		opns1 m=(int a,int b)->a+b;
		int res=m.add(100,200);
		System.out.println(res);
		
	}

}
