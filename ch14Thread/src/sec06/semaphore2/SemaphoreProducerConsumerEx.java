package sec06.semaphore2;

import java.util.concurrent.Semaphore;

class SharedResource {
	private int barSize;
	private Semaphore sem1, sem2;
	
	public SharedResource() {
		barSize = 0;
		sem1 = new Semaphore(1);
		sem2 = new Semaphore(0);
	}
	
	public void fill() {
		try {
			sem1.acquire();
			
			barSize++;
			System.out.printf("fill(): %d -> ", barSize);
			
			sem2.release();
		} catch (InterruptedException e) {}
	}
	
	public void consume() {
		try {
			sem2.acquire();
			
			barSize--;
			System.out.printf("consume(): %d\n", barSize);
			
			sem1.release();
		} catch (InterruptedException e) {}
	}
	
	public int getBarSize() {
		return barSize;
	}
}

class Producer extends Thread {
	String name;
	SharedResource resource;
	
	public Producer(String name, SharedResource resource) {
		this.name = name;
		this.resource = resource;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.printf("[%2d] ", i + 1);
			resource.fill();
			
			try {
				sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Consumer extends Thread {
	String name;
	SharedResource resource;
	
	public Consumer(String name, SharedResource resource) {
		this.name = name;
		this.resource = resource;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			resource.consume();
			
			try {
				sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class SemaphoreProducerConsumerEx {

	public static void main(String[] args) {
		SharedResource resource = new SharedResource();
		
		Thread t1 = new Producer("Producer", resource);
		Thread t2 = new Consumer("Consumer", resource);
		
		try {
			t1.start();
			t2.start();
			
			t1.join();
			t2.join();
		} catch (InterruptedException e) {}
		
		System.out.println();
		System.out.printf("Thread t1, t2 are terminated. (barSize: %d)\n",
							resource.getBarSize());
	}

}
