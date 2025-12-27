package ch06Class.circle;

public class Circle {
	int radius;
	public Circle() {
		this.radius = 1;
	} // 일단 객체가 생성될 때 아무것도 없으면 1로 설정이되는거고,
	
	public Circle(int radius) {
		this.radius = radius;
	} // 만약 파라미터가 있으면 해당 파라미터 값으로 설정하는 것.
	
	public int getRadius() {
		return this.radius;
	}
	
	public double getArea() {
		return 3.14 * radius * radius;
	}
	
	public Circle getMe() {
		return this;
	} // 객체가 자신의 레퍼런스를 리턴함. 그래서 타입이 Circle인 것.
	
	/*

	int radius;
	public Circle(int radius) {
		this.radius = radius;
	} -> new Circle(1) 이런식으로 생성했다면 아래 생성자는 실행이 되지 않고,
	해당 생성자만 실행되며 radius에는 1이라는 값이 들어가게 된다.
	
	public Circle() {
		this(0);
	} -> 이건 new Circle(); 이런식으로 객체를 생성했을 경우 실행되는 것.
	이렇게 되면 this(0);가 실행되면서 radius 값에 0이 들어가게 됨.
	this(1); 이렇게 하면 당연히 radius에 1이 들어가게 됨.
	
	double calcArea() {
		return 3.14 * this.radius * this.radius;
	}
	
	
	 */
}
