package Method;

public class Calci3 {
	public int add(int x,int y)
	{
		int sum =x+y;
		return sum;
			
	}
	public static void main(String[] args) {
		
		Calci3 c=new Calci3();
		int i =c.add(250,350);
		System.out.println("Return printed inside main()"+i);
		
	} 
	

}
