package ch06Class.earth;

public class EarthExample {
	static final int NUM = 100; // main에는 선언이 불가능 하지만, main 밖에는 선언 가능

	public static void main(String[] args) {
		//	static final int NUM = 100; main 함수 안에는 static final 선언 불가 
		System.out.println("지구의 반지름: " + Earth.EARTH_RADIUS + "km");
		System.out.println("지구의 표면적: " + Earth.EARTH_SURFACE_AREA + "km^2");
	}

}
