package sec06.exam01;

public class ExceptionTest {
	public ExceptionTest() {}
	
	
	// 예외를 add() 메소드를 호출한 곳으로 던짐 (처리)
	public void add(String a, String b) throws NumberFormatException {
		int sum = Integer.parseInt(a) + Integer.parseInt(b);
		System.out.println(a + "," + b + "의 합은" + sum);
	}
}
