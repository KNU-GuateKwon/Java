package FunctionToLambda;


interface A {
	void method1();
}
interface B {
	void method2(int a);
}
interface C {
	int method3();
}
interface D {
	double method4(int a, double b);
}

public class FunctionToLambda {

	public static void main(String[] args) {
		A a1 = () -> {System.out.println("A: 입력값, 리턴값 없음");};
		a1.method1();
		A a2 = () -> System.out.println("A: 입력값, 리턴값, 괄호 없음");
		a2.method1();
		
		B b1 = (int a) -> {System.out.println("B 입력값: " + a);};
		b1.method2(5);
		B b2 = (int a) -> System.out.println("B 입력값: " + a);
		b2.method2(10);

		C c1 = () -> {return 4;};
		System.out.println("c1 return: " + c1.method3());
		C c2 = () -> 10;
		System.out.println("c2 return: " + c2.method3());
		
		D d1 = (a, b) -> {return a + b;};
		System.out.println("d1 return: " + d1.method4(1, 3.2));
		D d2 = (a, b) -> a + b;
		System.out.println("d2 return: " + d2.method4(10, 10.5));
	}
}
