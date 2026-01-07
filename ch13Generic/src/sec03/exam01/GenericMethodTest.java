package sec03.exam01;

public class GenericMethodTest {
	public static <T> void printArray(T[] inputArray) {
		for (T element : inputArray) {
			System.out.printf("%s ", element);
		}
		
		System.out.println();
	}

	public static void main(String[] args) {
		Integer[] intArray = {1, 2, 3, 4, 5};
		Double[] doubleArray = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7};
		Character[] charArray = {'H', 'E', 'L', 'L', 'O' };
		
		System.out.println("Array intArray: ");
		printArray(intArray);
		System.out.println("Array doubleArray: ");
		printArray(doubleArray);
		System.out.println("Array charArray: ");
		printArray(charArray);
	}

}
