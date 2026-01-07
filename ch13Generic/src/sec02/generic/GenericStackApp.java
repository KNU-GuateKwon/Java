package sec02.generic;

public class GenericStackApp {

	public static void main(String[] args) {
		System.out.println("String Stack");
		GenericStack<String> stringStack = new GenericStack<String>(3);
		stringStack.push("Seoul");
		stringStack.push("Busan");
		stringStack.push("Dague");
		
		int size = stringStack.getSize();
		for (int n = 0; n < size; n++) {
			System.out.println("Stack size: " + stringStack.getSize());
			System.out.println(" -> pop(): " + stringStack.pop());
		}
		
		System.out.println("Integer Stack");
		GenericStack<Integer> intStack = new GenericStack<Integer>(3);
		intStack.push(1);
		intStack.push(3);
		intStack.push(5);
		
		size = intStack.getSize();
		for (int n = 0; n < size; n++) {
			System.out.println("intStack size: " + intStack.getSize());
			System.out.println(" -> pop(): " + intStack.pop());
		}
	}

}
