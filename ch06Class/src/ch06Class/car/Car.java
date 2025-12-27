package ch06Class.car;

public class Car {
	String company;
	String model;
	String color;
	int maxSpeed;
	int speed;
	// 위의 값들은 heap에 올라간다.
	
	public Car() { // -> method area에 올라감 하나만 있으면 되니까. 
		this.company = "Hyundai Motors";
		this.model = "Granduer";
		this.color = "black";
		this.maxSpeed = 350;
		this.speed = 0;
	}
}
