package MultiThreading;

class MyTab2 extends Thread implements Runnable{
@Override
public void run() {
	for(int i=1;i<=10;i++) {
		System.out.println("2 * "+ i+ "="+(2 * i));
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
}
class MyTab3 extends Thread implements Runnable{

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println("3 * "+ i+ "="+(3 * i));
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
	}
	
		
	}
	
class MyTab4  extends Thread implements Runnable{

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println("4 * "+ i+ "="+(4 * i));
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
	}
	
		
	}
	

public class MyRunnable2 {
	public static void main(String[] args) {
		MyTab2 t1=new MyTab2();
		MyTab3 t2=new MyTab3();
		MyTab4 t3=new MyTab4();
		try {
		
		t3.start();
		t3.join();
		
		t2.start();
		t2.join();
		
		t1.start();
		t1.join();
		
		System.out.println("main thread completed");
		}catch(InterruptedException e) {
			e.printStackTrace();
		}	
		
	}
}
