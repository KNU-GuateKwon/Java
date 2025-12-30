package sec05.exam01;

public class StringExample01 {

	public static void main(String[] args) {
		String str = "Hello String";
		CharSequence cs;
		
		// String -> CharSequence 변환 (upcasting)
		cs = str;
		System.out.println("CharSequence: " + cs);
		
		str = cs.toString();
		str = (String)cs;
		str = String.valueOf(cs);
		
		if (str instanceof String) {
			System.out.println("String: " + str);
		} else {
			System.out.println(str.getClass());
		}
		System.out.println(str.getClass());

	}

}
