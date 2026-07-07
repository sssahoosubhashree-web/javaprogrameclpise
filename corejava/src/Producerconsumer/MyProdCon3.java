package Producerconsumer;

class Producer1 extends Thread {
	Queue1 q;

	public Producer1(Queue1 k) {
		q = k;
	}

	@Override
	public void run() {
		int i = 0;
		for (;;) {
			q.store(i++);
		}
	}

}

class Queue1 {
	int x;
	boolean is_data_present = false;

	synchronized public void store(int j) {

		try {
			while (is_data_present == false) {
				wait();
			}
			x = j;
			Thread.sleep(1000);
			System.out.println("Producer Produced " + x);
			is_data_present = true;
			notify();
			

		} catch (InterruptedException e) {
			System.out.println("Some issue occured");
//			e.printStackTrace();
		}
	}

	synchronized public void retrieve() {
		try {
			if (is_data_present == true) {
				Thread.sleep(1000);
				System.out.println("Consumer consumed " + x);
				is_data_present = false;
				notify();
				
			} else {
				wait();
			}

		} catch (InterruptedException e) {
			System.out.println("Some issue occured");
//			e.printStackTrace();
		}
	}

}

class Consumer1 extends Thread {
	Queue1 b;

	public Consumer1(Queue1 q) {
		b = q;
	}

	@Override
	public void run() {
		for (;;) {
			b.retrieve();

		}

	}
}

public class MyProdCon3 {

	public static void main(String[] args) {

		Queue1 q = new Queue1();
		Producer1 producer = new Producer1(q);
		Consumer1 consumer = new Consumer1(q);
		producer.start();
		consumer.start();

	}

}