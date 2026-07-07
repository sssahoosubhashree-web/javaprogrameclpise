package MultiThreading;
class MyTaskChar implements Runnable{
	@Override
	public void run() {
		for (char c=65;c <= 75; c++) {
			try {
				Thread.sleep(1000);
				System.out.println(c);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
class MyTaskNum implements Runnable{

	@Override
	public void run() {
		for(int i = 1;i <= 10;i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		
	}
	
}
class MyTaskTab implements Runnable{

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println("2 * "+ i+ "="+(2 * i));
			
            try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		
		}
		
	}
	
}

public class MyRunnable {
	public static void main(String[] args) {
		MyTaskChar t1=new MyTaskChar();
		MyTaskNum t2=new MyTaskNum();
		MyTaskTab t3=new MyTaskTab();
		Thread th1=new Thread(t1);
		Thread th2=new Thread(t2);
		Thread th3=new Thread(t3);
		th1.start();
		th2.start();
		th3.start();
		
		
			
	}

}


	

