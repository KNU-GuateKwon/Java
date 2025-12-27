package sec03.exam01;

public class SmartPhone extends Phone {
	public SmartPhone(String model, String color) {
		super(); // Phone 클래스에 생성자가 없기 때문에 필수
		this.model = model;
		this.color = color;
		System.out.println("SmartPhone(String model, String color) 생성자 실행됨");
	}
}
