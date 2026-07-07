package MYAbstraction;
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
		public void takeOff() {
			System.out.println("Cargoplane is takeoff with heavy weight");
		}
		public void fly() {
			System.out.println("Cargoplane is Flying with 100 passenger");
		}
		public void land() {
			System.out.println("Cargoplane is landing with in 10min");
		}
	}
	class FighterPlane extends Plane {
		public void takeOff() {

			System.out.println("FighterPlane is takeoff with heavy weight");
		}
		public void fly() {
			System.out.println("FighterPlane is Flying with 100 passenger");
		}
		public void land() {
			System.out.println("FighterPlane is landing with in 10min");
		}
	}
	class PassengerPlane extends Plane {
		public void takeOff() {

			System.out.println("PassengerPlane is takeoff with heavy weight");
		}
		public void fly() {
			System.out.println("PassengerPlane is Flying with 100 passenger");
		}
		public void land() {
			System.out.println("PassengerPlane is landing with in 10min");
		}
	}
	public class Plane1 {
		public static void main(String[] args) {
			CargoPlane cp = new CargoPlane();
			cp.takeOff();
			cp.fly();
			cp.land();
			System.out.println();
			FighterPlane fp = new FighterPlane();
			fp.takeOff();
			fp.fly();
			fp.land();
			System.out.println();
			PassengerPlane pp = new PassengerPlane();
			pp.takeOff();
			pp.fly();
			pp.land();
		}
	}
