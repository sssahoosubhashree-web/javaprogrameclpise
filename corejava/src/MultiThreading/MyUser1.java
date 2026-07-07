package MultiThreading;
class MyDemo extends Thread{
	@Override
	public void run() {
		for(;;) {
			try {
				Thread.sleep(1000);
				System.out.println("user Thread");
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}
}

public class MyUser1 {

	public static void main(String[] args) {
		System.out.println("main thread started");
		MyDemo md=new MyDemo();
		md.start();
		System.out.println("main thread ended");

	}

}
