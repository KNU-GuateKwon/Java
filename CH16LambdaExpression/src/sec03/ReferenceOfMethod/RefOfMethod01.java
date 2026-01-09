package sec03.ReferenceOfMethod;

interface A {
	void abc(String s1);
}

class B {
	void printString(String s) {
		System.out.println(s);
	}
	
	static void printStringLen(String s) {
		System.out.println("String lenth: " + s.length());
	}
}


public class RefOfMethod01 {

	public static void main(String[] args) {
		A a1 = (s1) -> System.out.println("Lambda: " + s1);
		a1.abc("Hello");
		
		A a2 = (s1) -> B.printStringLen(s1);
		a2.abc("Hello World");
		
		System.out.println();
		
		B b = new B();
		A a3 = b::printString;
		a3.abc("Instance Method Reference");
		
		A a4 = B::printStringLen; // static method는 객체 생성하지 않고 바로 참조하여 사용가능. 
		a4.abc("Static Method Reference");
	}

}
