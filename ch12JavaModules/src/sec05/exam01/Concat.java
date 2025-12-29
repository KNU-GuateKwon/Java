package sec05.exam01;

public class Concat {

	public static void main(String[] args) {
		String str = "Hello";
		str += "World";
		
		String s = new String("Hello");
		String t = s.concat("Java"); // 새로운 객체를 리턴 
		
		System.out.println(s);
		System.out.println(t);
	}
}
