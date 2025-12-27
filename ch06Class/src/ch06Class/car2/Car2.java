package ch06Class.car2;

public class Car2 {
	String company = "현대자동차";
	String model;
	String color;
	int maxSpeed;
	
	// 생성자 오버로딩
	Car2(String model) {
		this(model, "은색", 250); // -> 이 this 함수로 생성자를 호출해서 필드 초기화
	}
	Car2(String model, String color) {
		this(model, color, 250);
	}
	Car2(String model, String color, int maxSpeed) {
		this.model = model;
		this.color = color;
		this.maxSpeed = maxSpeed;
	}
	
}
