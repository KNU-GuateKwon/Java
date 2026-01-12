// 2021115744 권구태
public class Player extends Thread {
	private int lifeTime;
	private int success;
	int size;
	GameBoard board;


	public Player(String name, GameBoard board) {
		super(name);
		this.board = board;
		this.lifeTime = 3;
		this.success = 0;
	}
	
	@Override
	public void run() {
		while(true) {
			if (getLifeTime() == 0 || board.getRemainResources() == 0) {
				System.out.printf("%s thread finished! (lifetime: %d)\n", 
						getName(), 
						getLifeTime());
				break;
			} 
			
			board.findMine(board.row, this);
			try {
				Thread.sleep(1000); 
				/* sleep(n) 호출 시:
				 * 1. 현재 스레드는 Running 상태에서 TIMED_WAITING 상태로 전환되어 CPU 점유를 포기한다.
				 * 2. OS 스케줄러는 Ready Queue(실행 대기 큐)에서 기다리는 다른 스레드를 선택해 실행시킨다.
				 * 3. 지정된 시간이 지나면, 스레드는 다시 Runnable(실행 대기) 상태가 되어 Ready Queue로 진입하여 자신의 차례를 기다린다.
				 */
			} catch (InterruptedException e) {
				/* InterruptedException을 사용하는 이유는 해당 스레드가 잠든 후, 
				 * 급히 일어나서 특정 task를 실행해야 하는 상황이 생길 수 있다.
				 * 그럴 때, 다른 스레드는 잠든 스레드를 깨우고, 
				 * 자다 일어난 스레드는 interrupt로 인해 일어난 후 해야 할 일을 
				 * catch 문에 있는 코드를 실행하면서 진행한다.
				 */
			}
		}
	}
	
	public int getLifeTime() {
		return lifeTime;
	}
	
	public int getSuccess() {
		return success;
	}
	
	public void increaseSuccess() {
		success++;
	}
	
	public void decreaseLifeTime() {
		lifeTime--;
	}
	
	public void displayResult() {
		System.out.printf("%s selected: %d, remained lifetime: %d\n", getName(), success, lifeTime);
	}
}
