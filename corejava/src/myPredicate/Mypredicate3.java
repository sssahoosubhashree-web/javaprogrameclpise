package myPredicate;

public class Mypredicate3 {
	public static void main(String[] args) {
		Runnable m1=()->{
		for(int i=1;i<=10;i++)
		{
			System.out.println("2* "+i+" ="+(2*i));
	
		}
		
	};
	Runnable m2=()->{
		for(int i=1;i<=10;i++)
		{
			System.out.println("3* "+i+" ="+(3*i));
	
		}
		
	};
	Runnable m3=()->{
		for(int i=1;i<=10;i++)
		{
			System.out.println("4* "+i+" ="+(4*i));
	
		}
		
	};
	Thread t1 =new Thread(m1);
	Thread t2 =new Thread(m2);
	Thread t3 =new Thread(m3);
	t1.start();
	t2.start();
	t3.start();

}
}
