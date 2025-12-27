package ch06Class.calculator;

public class Calculator {
	static double pi = 3.14159;
	static int plusStatic(int x, int y) {
		return x + y;
	}
	static int minusStatic(int x, int y) {
		return x - y;
	}
	
	public Calculator() {
		powerOn();
	}
	void powerOn() {
		System.out.println("전원을 켭니다. ");
	}
	void powerOff() {
		System.out.println("전원을 끕니다.");
	}
	int plus(int x, int y) {
		int result = x + y;
		return result;
	}
	double divide(int x, int y) {
		double result = -1;
		if (y != 0) {
			result = (double)x / (double)y;
		}
		return result;
	}
	
	
	// 메소드 오버로딩
	double areaRectangle(double width) {
		return width * width;
	}
	double areaRectangle(double width, double height) {
		return width * height;
	}
}
