package sec06.exam01;

public class ExceptionThrowsEx01 {

	public static void main(String[] args) {
		ExceptionTest test = new ExceptionTest();
		
		try {
			test.add("1", "A");
		} catch(NumberFormatException e) {
			System.out.println("NumberFormatException 발생: " + "입력한 값은 숫자가 아닙니다.");
		}
	}

}
