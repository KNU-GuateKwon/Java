package ch06Class.car;

public class CarExample {
	public static void main(String[] args) {
		Car myCar = new Car(); // myCar에는 heap에 올라가 있는 myCar 객체의 주소가 담겨있다.
		System.out.println("myCar 객체 주소: " + myCar);

		
		System.out.println("제작회사: " + myCar.company);
		System.out.println("모델명: " + myCar.model);
		System.out.println("색깔: " + myCar.color);
		System.out.println("최고속도: " + myCar.maxSpeed);
		System.out.println("현재속도: " + myCar.speed);
		
		myCar.speed = 60;
		System.out.println("수정된 속도: " + myCar.speed);

	}
}
