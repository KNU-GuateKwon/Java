package ch05Reference;

public class ReferenceVariableCompareExample {
	public static void main(String[] args) {
		int[] arr1;
		int[] arr2;
		int[] arr3;
		
		arr1 = new int[] {1, 2, 3};
		arr2 = new int[] {1, 2, 3};
		arr3 = arr2;

		System.out.println(arr1 == arr2);
		System.out.println(arr2 == arr3);
		
		System.out.printf("0x%x\n", System.identityHashCode(arr1));
		System.out.printf("0x%x\n", System.identityHashCode(arr2));
		System.out.printf("0x%x\n", System.identityHashCode(arr3));
		
		int intArray [] = new int[10];
		intArray[0] = 10;
		
		System.out.println(intArray[0]);
	}
}
