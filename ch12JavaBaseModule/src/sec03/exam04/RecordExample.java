package sec03.exam04;

public class RecordExample {

	public static void main(String[] args) {
		Member m = new Member("winter", "눈송이", 25);
		
		System.out.println(m.id());
		System.out.println(m.name());
		System.out.println(m.age());

		System.out.println(m);
		System.out.println();

		Member m1 = new Member("winter", "눈송이", 25);
		Member m2 = new Member("winter", "눈송이", 25);

		System.out.println("m.hashCode() : " + m.hashCode());
		System.out.println("m1.hashCode() : " + m1.hashCode());
		System.out.println("m2.hashCode() : " + m2.hashCode());
		System.out.println("m1.equals(m2) : " + m1.equals(m2));
		System.out.println(m.equals(m1));
		// 레코드에서는 내부 필드값이 같으면 같은 레코드라고 인식
		// 아무리 서로 다른 객체를 생성했다고 하더라도
		// 중복 레코드 삽입을 피하기 위해
		
	}

}
