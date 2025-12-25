package ch05Reference;

public class CharAtExample {

	public static void main(String[] args) {
		String ssn = "9506241230123";
		char gender = ssn.charAt(6);
		
		switch (gender) {
			case '1', '3' -> {
				System.out.println("남자입니다.");
			}
			case '2', '4' -> {
				System.out.println("여자입니다.");
			}
		}
	}

}
