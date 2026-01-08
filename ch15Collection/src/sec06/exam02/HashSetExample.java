package sec06.exam02;

import java.util.*;

public class HashSetExample {

	public static void main(String[] args) {
		Set<Member> set = new HashSet<Member>();
		
		set.add(new Member("홍길동", 30));
		set.add(new Member("홍길동", 30)); // 오버라이딩한 hashCode, equals 메소드 자동 호출
		
		System.out.println("총 객체 수: " + set.size());
	}

}
