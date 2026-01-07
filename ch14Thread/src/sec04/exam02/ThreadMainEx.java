package sec04.exam02;

public class ThreadMainEx {

	public static void main(String[] args) {
		Thread thread = Thread.currentThread();
		
		String name = thread.getName();
		long id = thread.threadId();
		int priority = thread.getPriority();
		Thread.State state = thread.getState();
		
		System.out.println("현재 스레드 이름: " + name);
		System.out.println("현재 스레드 ID: " + id);
		System.out.println("현재 스레드 우선순위 값: " + priority);
		System.out.println("현재 스레드 상태: " + state);
	}
}
