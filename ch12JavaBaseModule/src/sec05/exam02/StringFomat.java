package sec05.exam02;

public class StringFomat {

	public static void main(String[] args) {
		String dateMsg = String.format("%s: %d-%02d-%02d, 온도: %.1f", "날짜", 2025, 12, 29, 5.1);
		
		System.out.println(dateMsg);
	}

}
