package Inheritance;

public class MyBikes {
	
		public static void main(String[] args) {
			SuperBike sb = new SuperBike();
			sb.Accelerate();
			sb.ignite();
			sb.miledge();
			
			Moped mo = new Moped();
			mo.Accelerate();
			mo.ignite();
			mo.miledge();
			
			ElectricBike e = new ElectricBike();
			e.Accelerate();
			e.ignite();
			e.miledge();
			
		}

	}

	class Bike{
		public void Accelerate() {
			System.out.println("Bike Accelerate");

		}
		
		public void ignite() {
			System.out.println("Bike Starts");

		}
		
		public void miledge() {
			System.out.println("Bikes");

		}
		
		
		
	}

	class SuperBike extends Bike{
//		@Override
//		public void Accelerate() {
//			super.Accelerate();
//			System.out.println("SuperBike Accelerate");
//		}
		
		@Override
		public void ignite() {
			super.ignite();
			System.out.println("SuperBike Ignite");
		}
		
		@Override
		public void miledge() {
			super.miledge();
			System.out.println("SuperBike Miledge");
		}
		
	}

	class Moped extends Bike{
		@Override
		public void Accelerate() {
			super.Accelerate();
			System.out.println("Moped Accelerate");
		}
		
	}

	class ElectricBike extends Bike{
		@Override
		public void Accelerate() {
			super.Accelerate();
			System.out.println("ElectricBike Accelerate");
		}
		
		@Override
		public void ignite() {
			super.ignite();
			System.out.println("ElectricBike Ignite");
		}
		
		@Override
		public void miledge() {
			super.miledge();
			System.out.println("ElectricBike Miledge");
		}
		
	}


