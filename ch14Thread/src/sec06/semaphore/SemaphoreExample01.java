package sec06.semaphore;

import java.util.concurrent.Semaphore;

class Resource {
	int num;
	public Resource() {
		num = 0;
	}
}

class MyThread1 extends Thread {
	Semaphore semaphore;
	Resource resource;
	String name;
	public MyThread1(String name, Semaphore sem, Resource res) {
		this.name = name;
		this.semaphore = sem;
		this.resource = res;
	}
	
	public void run() {
		try {			
			System.out.printf("%s acquired the semaphore(permits: %d)\n",
				name, semaphore.availablePermits());
			semaphore.acquire();
			System.out.printf("%s acquired the semaphore(permits: %d)\n",
					name, semaphore.availablePermits());
			for (int i = 0; i < 5; i++) {
				resource.num++;
				System.out.println(name + ": " + resource.num);
				Thread.sleep(10);
			}
			System.out.printf("%s acquired the semaphore(permits: %d)\n",
					name, semaphore.availablePermits());
			semaphore.release();
			System.out.printf("%s acquired the semaphore(permits: %d)\n",
					name, semaphore.availablePermits());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class SemaphoreExample01 {
	
	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(1);
		Resource resource = new Resource();
		
		Thread t1 = new MyThread1("A", semaphore, resource);
		Thread t2 = new MyThread1("B", semaphore, resource);
		
		try {
			t1.start();
			t2.start();
			
			t1.join();
			t2.join();
		} catch(InterruptedException e) {}	
		
		System.out.println("Terminated t1, t2, Resource.num: " + resource.num);
	}
	
}
