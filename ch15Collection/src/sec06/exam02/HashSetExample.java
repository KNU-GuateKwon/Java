package sec06.exam02;

import java.util.*;

public class HashSetExample {

	public static void main(String[] args) {
		Set<Member> set = new HashSet<Member>();
		
		set.add(new Member("홍길동", 30));
		set.add(new Member("홍길동", 30)); // 오버라이딩한 hashCode -> equals 순으로 메소드 자동 호출
		// 사용자 정의 객체 set 같은 경우 사용자 재정의를 해줘야 함.
		// 재정의 안하면 Object의 메소드를 호출하는가?
		
		System.out.println("총 객체 수: " + set.size());
	}
}
