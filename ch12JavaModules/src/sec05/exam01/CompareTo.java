package sec05.exam01;

public class CompareTo {

	public static void main(String[] args) {
		String str1 = "C++";
		String str2 = "Java";
		
		int res = str1.compareTo(str2); // res = str1 - str2
		System.out.println("res: " + res);
		
		if (res == 0) {
			System.out.println("the same");
		} else if (res < 0) {
			System.out.println(str1 + " < " + str2);
		} else {
			System.out.println(str1 + " > " + str2);
		}
	}

}
