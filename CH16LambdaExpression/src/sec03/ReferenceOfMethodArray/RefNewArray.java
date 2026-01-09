package sec03.ReferenceOfMethodArray;

import java.util.Arrays;

interface ArrayInterface {
	int[] create(int len);
}

public class RefNewArray {

	public static void main(String[] args) {
		
		// 익명 이너 클래스 
		ArrayInterface a1 = new ArrayInterface() {
			@Override
			public int[] create(int len) {
				return new int[len];
			}
		};
		int[] array1 = a1.create(3);
		System.out.println(Arrays.toString(array1));
		
		
		// 람다식
		ArrayInterface a2 = (len) -> new int[len];
		int[] array2 = a2.create(5);
		System.out.println(Arrays.toString(array2));
		
		// 배열 생성자 참조
		ArrayInterface a3 = int[]::new;
		int[] array3 = a3.create(10);
		System.out.println(Arrays.toString(array3));
		
	}

}
