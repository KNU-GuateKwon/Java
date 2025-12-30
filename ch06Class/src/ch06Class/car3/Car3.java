package ch06Class.car3;

public class Car3 {
	private int speed;
	private boolean stop;
	
	public int getSpeed() {
		return this.speed;
	}
	public void setSpeed(int speed) {
		if (speed < 0) {
			this.speed = 0;
			return;
		} else {
			this.speed = speed;
		}
	}
	
	public boolean isStop() {
		return stop;
	}
	public void setStop(boolean stop) {
		this.stop = stop;
		if (stop == true) this.speed = 0;
		/*
		 * setStop이라는 method가 public이기 때문에, 외부에서 해당 메소드가 있다는 사실만 가지고 단순히 해당 함수를 호출하여 사용.
		 * 해당 함수의 내부 로직이나 구현은 외부에서는 절대 모른다. 이를 숨기기 위하여 getter/setter를 사용함.
		 */
	}
}
