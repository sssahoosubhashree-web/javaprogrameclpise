package Method;

public class Calci2 {
public int add(int x,int y)
{
	int sum=x+y;
	return sum;
}
	public static void main(String[] args) {
		
	Calci2 c=new Calci2();
	int i= c.add(250,350);
System.out.println("Result printed inside main()"+i);
	
}
}


