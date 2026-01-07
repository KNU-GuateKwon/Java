package sec09.threadPoolCallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;

public class CallableSubmitExample {

	public static void main(String[] args) {
		
		// ExecutorService 생성
		ExecutorService executorService = Executors.newFixedThreadPool(5);
		
		for(int i = 0; i < 100; i++) {
			final int idx = i;
			Future<Integer> future = executorService.submit(new Callable<Integer>() {
				/*
			 	1. Callable 객체 생성
				2. submit() 호출
				3. Executor가 내부에서 FutureTask 생성
				4. 작업을 큐에 넣음
				5. 워커 스레드가 가져가 실행
				6. call() 실행
				7. 결과 저장
				8. Future.get()으로 결과 조회 가능
				 */
				
				@Override
				public Integer call() throws Exception {
					int sum = 0;
					for (int i = 1; i <= idx; i++) {
						sum += i;
					}
					Thread thread = Thread.currentThread();
					System.out.println("[" + thread.getName() + "] 1~" + idx + " 합 계산");
					return sum;
				}
			});
			
			try {
				int result = future.get(); // 여기서 스레드가 작업을 처리하고 future에 값을 리턴해줄때까지 대기
				System.out.println("   리턴값: " + result);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		executorService.shutdown();
	}

}
