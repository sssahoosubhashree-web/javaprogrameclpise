package Abstraction;
abstract class Bike{
	public abstract  void ignite();
	 public abstract void ChangeGear();
	 
	 public  abstract void accelerate();
	 
	 public  abstract void applyBrake();
}
abstract class  superBike extends Bike{

}
class HayaBuzza extends superBike{

	@Override
	public void ignite() {
		System.out.println("HayaBuzza ignited");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void ChangeGear() {
		System.out.println("HayaBuzza is changegear");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void accelerate() {
		System.out.println(" HayaBuzza1  is accelerating");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void applyBrake() {
		System.out.println("HayaBuzza1 applied brake");
		// TODO Auto-generated method stub
		
	}

	
	
	}
class HayaBuzza2 extends HayaBuzza{
	@Override
	public void ignite() {
		System.out.println("HayaBuzza2 ignited");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void ChangeGear() {
		System.out.println("HayaBuzza2 is changegear");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void accelerate() {
		System.out.println(" HayaBuzza2  is accelerating");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void applyBrake() {
		System.out.println("HayaBuzza2 applied brake");
		// TODO Auto-generated method stub
		
	}

	
	
}
	


public class MyGarage {

	public static void main(String[] args) {
	Bike hb=new HayaBuzza();
		hb.ignite();
		hb.ChangeGear();
		hb.accelerate();
		hb.applyBrake();
		System.out.println();
		System.out.println();
		hb=new HayaBuzza2();
		hb.ignite();
		hb.ChangeGear();
		hb.accelerate();
		hb.applyBrake();
		
		
	}
}
