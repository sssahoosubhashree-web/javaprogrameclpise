package MultiThreading;

class Duty1 extends Thread{
	
	@Override
	public void run() {

		for(int i=1;i<=10;i++) {
			
			try {
				System.out.println("Typing "+i);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
}

class Duty2 extends Thread {
	@Override
	public void run() {
		for(;;) {
			
			try {
				System.out.println("Autocompletion");
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class Duty3 extends Thread {
	@Override
	public void run() {
		for(;;) {
			try {
				System.out.println("Autosave ");
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
	}
}

public class MyEclipse {

	public static void main(String[] args) {
		System.out.println("Main thread started");
		Duty1 t1 = new Duty1();
		Duty2 c1 = new Duty2();
		Duty3 s1 = new Duty3();
		c1.setDaemon(true);
		s1.setDaemon(true);
		t1.start();
		c1.start();
		s1.start();
		System.out.println("Main thread ended");

	}

}


