package sec02.exam02;

public class InterruptedExceptionApp {
	
	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) {
			System.out.print(i + " ");
			try {
				Thread.sleep(1000); // sleep 호출 시 InterruptedException 예외 처리 필수
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}	
	}
}
