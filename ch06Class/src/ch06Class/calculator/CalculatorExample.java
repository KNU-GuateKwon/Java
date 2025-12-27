package ch06Class.calculator;

public class CalculatorExample {

	public static void main(String[] args) {
		Calculator myCalc = new Calculator();
		
		myCalc.powerOn();
		
		int result1 = myCalc.plus(5, 6);
		System.out.println("result1: " + result1);
		
		int x = 10;
		int y = 4;
		double result2 = myCalc.divide(x, y);
		System.out.println("result2: " + result2);
		
		myCalc.powerOff();
		
		
		Calculator myCalcu = new Calculator();
		
		double result3 = myCalcu.areaRectangle(10);
		double result4 = myCalcu.areaRectangle(10, 20);

		System.out.println("정사각형의 넓이: " + result3);
		System.out.println("직사각형의 넓이: " + result4);
		
		
		double result5 = 10 * 10 * Calculator.pi;
		int result6 = Calculator.plusStatic(10, 5);
		int result7 = Calculator.minusStatic(10, 5);
		
		System.out.println("result5: " + result5);
		System.out.println("result6: " + result6);
		System.out.println("result7: " + result7);

	}
}
