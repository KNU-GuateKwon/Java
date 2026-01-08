package sec01.exam01;

public class SimpleGenericEx {

	public static void main(String[] args) {

		MyClass<String> m1 = new MyClass<String>();
		m1.set("hello");
		System.out.println(m1.get());
		
		MyClass<Integer> m2 = new MyClass<Integer>();
		m2.set(100);
		System.out.println(m2.get());
	}

}
