package Inheritance;
class Plane {
	public void takeoff() {
		System.out.println("Plane is taking off");
	}

	public void fly() {
		System.out.println("Plane is flying");
	}

	public void land() {
		System.out.println("Plane is Landing");
	}
}

class CargoPlane extends Plane {
	@Override
	public void fly() {
		System.out.println("cargoPlane flies at lower height");
		super.fly();
	}

	public void carryCargo() {
		System.out.println("Cargo plane carries cargo");

	}
}

class PassengerPlane extends Plane {
	@Override
	public void fly() {
		System.out.println("cargoPlane flies at heigher height");
		super.fly();
	}

	public void carryPassenger() {
		System.out.println("Passenger plane carries passenger");
	}
}

class FighterPlane extends Plane {
	@Override
	public void fly() {
		System.out.println("cargoPlane flies at middle height");
		super.fly();
	}

	public void carryArms() {
		System.out.println("Fighter plane carries weapons");
	}

}
class Airport {

    public static void permit(Plane p) {

        System.out.println("Airport allowing the plane inside permit");

        p.takeoff();
        p.fly();
        p.land();

        System.out.println();
    }
}
public class MyJets {

	public static void main(String[] args) {
		CargoPlane cp = new CargoPlane();
		PassengerPlane pp = new PassengerPlane();
		FighterPlane fp = new FighterPlane();
		
		Airport.permit(cp);
		Airport.permit(pp);
		Airport.permit(fp);
		
		//Plane p;
		//FighterPlane fp = new FighterPlane();
		//p=fp;
		//p.fly();
		//((FighterPlane) p).carryArms();
//		fp.takeoff();
//		fp.fly();
//		fp.land();
		//CargoPlane cp = new CargoPlane();
//		p=cp;
//		p.fly();
//		((CargoPlane) p).carryCargo();
		
//		cp.takeoff();
//		cp.fly();
//		cp.land();
		//PassengerPlane pp = new PassengerPlane();
//		p=pp;
//		p.fly();
//		((PassengerPlane) p).carryPassenger();
//		pp.takeoff();
//		pp.fly();
//		pp.land();
//		System.out.println(" ");
//		System.out.println(" ");
//		System.out.println(" ");
		System.out.println();
	}

}