package sec03.exam01;

public class EqualsExample {

	public static void main(String[] args) {
		Member obj1 = new Member("blue");
		Member obj2 = new Member("blue");
		Member obj3 = new Member("red");
		
		System.out.println(obj1);
		System.out.println(obj2);
		System.out.println(obj3);
		
		if (obj1.equals(obj2)) {
			System.out.println("obj1과 obj2는 동등합니다.");
		} else {
			System.out.println("obj1과 obj2는 동등하지 않습니다.");
		}
		
		if (obj2.equals(obj3)) {
			System.out.println("obj2과 obj3는 동등합니다.");
		} else {
			System.out.println("obj2과 obj3는 동등하지 않습니다.");
		}
		/* 원래의 equals 함수는 Object 클래스(최상위 super 클래스)의 equals 였기에 주소가 같은지부터 체크하고
		 * 주소가 다르다면(실제 위의 사례에서는 obj1,2,3 모두 새 클래스를 생성하였기 때문에 주소가 다름
		 * 그러나 Member class 에서 equals 를 재정의 했기 때문에 단순히 내부 필드 값이 같은지(즉, String 이 같은지)
		 * 문자열만 같으면 같은 객체라고 리턴을 하게 된다.
		 */
		
	}

}
