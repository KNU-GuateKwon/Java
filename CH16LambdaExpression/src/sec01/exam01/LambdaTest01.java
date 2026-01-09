package sec01.exam01;

interface A {
	abstract public int add(int x, int y);
}

class B implements A {
	public int add(int x, int y) {
		return x + y;
	}
}


public class LambdaTest01 {
	// 일반 클래스 생성 및 메소드 사용
	public static void main(String[] args) {
		B b = new B();
		int result = b.add(1, 2);
		System.out.println(result);
	}
}
