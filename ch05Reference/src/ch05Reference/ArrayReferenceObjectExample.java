package ch05Reference;

public class ArrayReferenceObjectExample {

	public static void main(String[] args) {

		String[] strArray = new String[3];
		strArray[0] = "Java";
		strArray[1] = "Java";
		strArray[2] = new String("Java");
		
		System.out.println( strArray[0] == strArray[1] );
		System.out.println( strArray[0] == strArray[2] );
		System.out.println( strArray[0].equals(strArray[2]) );
		
		System.out.printf("strArray[0] 주소: 0x%x\n", System.identityHashCode(strArray[0]) );
		System.out.printf("strArray[1] 주소: 0x%x\n", System.identityHashCode(strArray[1]) );
		System.out.printf("strArray[2] 주소: 0x%x\n", System.identityHashCode(strArray[2]) );
	}
}
