package MultiThreading;

class Myuser1 extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			try {
				System.out.println("main thread excuting  " + i);
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Demo extends Thread {
	@Override
	public void run() {
		for (;;) {
			try {
				System.out.println("Daemon thread supporting main thread");
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

		}
	}
}

public class MyDaemonExe {

	public static void main(String[] args) {
		System.out.println("main thread started");
		Myuser1 m1 = new Myuser1();
		MyDemo u1 = new MyDemo();
		u1.setDaemon(true);
		m1.start();
		u1.start();
		System.out.println("main thread ended");

	}
}
