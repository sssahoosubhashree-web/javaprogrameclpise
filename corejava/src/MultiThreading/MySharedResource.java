package MultiThreading;
class Whiteboard implements Runnable{
	@Override
	 synchronized public void run() {
		String name=Thread.currentThread().getName();
		try {
			System.out.println(name+" trying to accerss whiteboard");
			Thread.sleep(1000);
			System.out.println(name+" got to accerss whiteboard");
			for(int i=1;i<=10;i++)
			{
				System.out.println(name+" writing to accerss whiteboard");
				Thread.sleep(2000);
				
			}
			System.out.println(name+" completed to accessing whiteboard");
			
			
		}catch(InterruptedException e) {
			e.printStackTrace();
			
		}
	}
	
}


public class MySharedResource {

	public static void main(String[] args) {
		Whiteboard w=new Whiteboard();
		Thread t1=new Thread(w);
		t1.setName("java");
		Thread t2=new Thread(w);
		t2.setName("AWS");
		Thread t3=new Thread(w);
		t3.setName("cyber");
		t1.start();
		t2.start();
		t3.start();
		t1.setPriority(3);
		t2.setPriority(6);
		t3.setPriority(1);
		
		
		

	}

}
