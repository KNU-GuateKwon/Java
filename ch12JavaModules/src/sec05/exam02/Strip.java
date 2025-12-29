package sec05.exam02;

public class Strip {

	public static void main(String[] args) {
		int count = 0;
		
		for (int i = 0; i < 65536; i++) {
			if (Character.isWhitespace(i)) { // i가 공백문자에 해당되는 숫자일 경우
				count++;
				System.out.printf("0x%x, ", i);
			}
		}
		System.out.println("Whitespace count: " + count);
	}

}
