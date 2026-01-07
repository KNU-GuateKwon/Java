package sec01.exam02;

public class SimpleThreadTest {

	public static void main(String[] args) {
		
		SimpleThread s[] = new SimpleThread[3];
		for (int i = 0; i < s.length; i++) {
			s[i] = new SimpleThread();
			s[i].run(); // 쓰레드를 새로 생성하여 run() 메소드를 호출하는 것이 아닌, 메인 스레드 안에서 그냥 run()만 3번 호
			s[i].start(); // 쓰레드를 새로 생성하여 run() 메소드를 호출. 서로 다른 쓰레드에서의 run()
		}
	}

}
