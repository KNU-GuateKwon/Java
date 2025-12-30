package ch06Class.car3;

public class Car3Example {

	public static void main(String[] args) {
		Car3 myCar3 = new Car3();
		
		myCar3.setSpeed(-30);
		// myCar.speed = 50; -> 컴파일 에러 
		System.out.println("현재속도: " + myCar3.getSpeed());
		
		myCar3.setSpeed(60);
		System.out.println("현재 속도: " + myCar3.getSpeed());
		
		if(!myCar3.isStop()) {
			myCar3.setStop(true);
		}
		System.out.println("현재 속도: " + myCar3.getSpeed());
	}

}
