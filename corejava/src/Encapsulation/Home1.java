package Encapsulation;


class Fan {
	int range;
	int speed;
	
	

	public int getrange() {
		return range;
	}



	public void setrange(int range) {
	if(range<=5)
	{
		this.range=range;
	}
	else
	{
		System.out.println("Range can't be greater 5");
	}
	}



	public int getspeed() {
		return speed;
	}



	public void setspeed(int speed) {
		if(speed<=50)
		{
			this.speed=speed;
		}
		else
		{
			System.out.println("the fan speed is not greater than 5");
		}
	}



	public void airflow() {
		System.out.println("The fan gives cool air");
	}
}

public class Home1 {
	public static void main(String[] args) {
		 Fan f = new Fan();
		f.setrange(50);
		f.setspeed(60);
		System.out.println(f.getrange());
		System.out.println(f.getspeed());

	}
}