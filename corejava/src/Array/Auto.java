package Array;


public class Auto {

	String name;
	String brand;
	double cost;
	double mileage;	
	
	public void ignite() {
		System.out.println("Auto gets ignited");

	}
	
	public static void main()
	{
		Auto c =new Auto();
		c.name="Audi A5";
		c.brand="Audi";
		c.cost=250000.50;
		c.mileage=25.5;
		System.out.println(c.name);
		System.out.println(c.brand);
		System.out.println(c.cost);
		System.out.println(c.mileage);
	}
}
	
		
		
	

