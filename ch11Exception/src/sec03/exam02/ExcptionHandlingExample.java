package sec03.exam02;

public class ExcptionHandlingExample {

	public static void main(String[] args) {
		String[] array = {"100", "1oo"};
		
		for (int i = 0; i <= array.length; i++) {
			try {
				int value = Integer.parseInt(array[i]);
				System.out.println("array[" + i + "]: " + value);
			} catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("배열 인덱스가 초과됨: " + e.getMessage());
			} catch(NumberFormatException e) {
				System.out.println("숫자로 변환할 수 없음: " + e.getMessage()); 
			} // catch 문으로 예외처리 할 때, 하위 클래스의 예외를 먼저 작성해야 함.
			// 즉, 상세한 예외를 먼저 작성해서 처리해야 함. 상위 클래스를 먼저 적으면, 아래의 예외는 도달 X
		}
	}

}
