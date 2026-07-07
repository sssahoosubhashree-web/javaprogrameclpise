package Encapsulation;

class Car1
 {
	String name;
	int cost;

	public Car1(String name)
	{
		this(100000);
		System.out.println("Inside name oneconstrutor");
		this.name=name;
	}

	public Car1(int cost) {
		this();
		System.out.println("Inside cost constructor");
		this.cost=cost;
	}
	public Car1() {
		System.out.println("Inside zero parameter Car");
	}

	public String getName()
	{
		return name;
	}
	
	public int getCost()
			{
		return cost;
			}
	
}

public class Garage {
	public static void main(String[] args) {
		Car1 c=new Car1(100000);
		System.out.println(c.getName());
		System.out.println(c.getCost());
		
		
		Car1 c1=new Car1();
		System.out.println(c1.getName());
		System.out.println(c1.getCost());
	}

}
