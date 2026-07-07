package Abstraction;

abstract class plane {
	public abstract void takeoff();

	public abstract void fly();

	public abstract void land();

}

class Cargoplane extends plane {
	public void takeoff() {
		System.out.println("cargoplane taking off");
	}

	public void fly() {
		System.out.println("cargo plane is flying");
	}

	public void land() {
		System.out.println("cargo plane is landing");
	}

}

class Passengerplane extends plane {
	public void takeoff() {
		System.out.println("passengerplane taking off");
	}

	public void fly() {
		System.out.println("passenger plane is flying");
	}

	public void land() {
		System.out.println("passenger plane is landing");
	}

}

class Fighterplane extends plane {
	public void takeoff() {
		System.out.println("fightererplane taking off");
	}

	public void fly() {
		System.out.println("fighterer plane is flying");
	}

	public void land() {
		System.out.println("fighter plane is landing");
	}

}

public class Jetfan {
	public static void main(String[] args) {

		Cargoplane cp = new Cargoplane();
		Passengerplane pp = new Passengerplane();
		Fighterplane fp = new Fighterplane();

		cp.takeoff();
		cp.fly();
		cp.land();
		pp.takeoff();
		pp.fly();
		pp.land();
		fp.takeoff();
		fp.fly();
		fp.land();
	}

}
