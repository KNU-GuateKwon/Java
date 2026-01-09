package sec01.exam03;

interface A {
	abstract public int add(int x, int y);
}

public class LambdaTest03 {

	public static void main(String[] args) {
		A lambda1 = (x, y) -> x + y;
		
		int result = lambda1.add(1, 2);
		System.out.println(lambda1);
		System.out.println(result);
	}
}
