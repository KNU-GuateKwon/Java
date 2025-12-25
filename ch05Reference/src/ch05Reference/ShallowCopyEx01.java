package ch05Reference;

import java.util.Arrays;

public class ShallowCopyEx01 {
	public static void main(String[] args) {
		int intArray[] = new int[5];
		
		int myArray[] = intArray;
		
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = i;
		}
		
		System.out.println("intArray[] 초기 값 할당 ");
		System.out.println("intArray[]: " + Arrays.toString(intArray));
		System.out.println("myArray[]: " + Arrays.toString(myArray));
		

		myArray[1] = myArray[1] + 10;
		System.out.println("myArray[1] 값 변경 이후 ");
		System.out.println("intArray[]: " + Arrays.toString(intArray));
		System.out.println("myArray[]: " + Arrays.toString(myArray));
	}
}
