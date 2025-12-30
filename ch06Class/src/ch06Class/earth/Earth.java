package ch06Class.earth;

public class Earth {
	static final double EARTH_RADIUS = 6400;
	static final double EARTH_SURFACE_AREA;
	
	static {
		EARTH_SURFACE_AREA = 4 * Math.PI *
							EARTH_RADIUS *
							EARTH_RADIUS;
	}
	
	public Earth() {
		// EARTH_SURFACE_AREA = 0.0 이렇게 초기화 못함.
		// 생성자 내부에서 static final 상수 초기화 안됨(final 특징)
		// static 상수는 Earth 객체 생성 이전에 만들어짐(static 특징)
		// 
	}
}
