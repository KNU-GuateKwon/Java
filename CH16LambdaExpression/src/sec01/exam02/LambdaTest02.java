package sec01.exam02;

interface A {
	abstract public int add(int x, int y);
}

public class LambdaTest02 {
	// 익명 클래스 사용.
	// 즉 인터페이스 및 해당 인터페이스의 추상화된 메소드를 클래스로 구체화하지 않고
	// 익명 클래스로 바로 생성해서 사용
	public static void main(String[] args) {
		
		A a = new A() {
			public int add(int x, int y) {
				return x + y;
			}
		};
		
		int result = a.add(1, 2);
		System.out.println(result);
	}
}
