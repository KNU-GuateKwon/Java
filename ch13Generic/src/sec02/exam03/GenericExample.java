package sec02.exam03;

class MyType {
	public MyType() {}
}

public class GenericExample {

	public static void main(String[] args) {
		Box box1 = new Box(); // 타입 지정 X -> object로 간
		box1.content = "100";
		
		Box box2 = new Box();
		box2.content = new String("100");
		
		Box box3 = new Box();
		box3.content = 100;
		
		boolean result1 = box1.compare(box2);
		System.out.println("result1: " + result1);
		
		boolean result2 = box2.compare(box3);
		System.out.println("result2: " + result2);		
		
		Box t1 = new Box();
		t1.content = new MyType();
		Box t2 = new Box();
		t2.content = new MyType();
		
		boolean result3 = t1.equals(t2);
		System.out.println("result3: " + result3);
	}

}
