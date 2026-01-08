package sec04.exam01;

import java.util.*;

public class LinkedListExample {

	public static void main(String[] args) {
		long startTime;
		long endTime;
		
		
		List<String> stringArray = new ArrayList<String>();
		
		startTime = System.nanoTime();
		for (int i = 0; i < 10000; i++) {
			stringArray.add(0, String.valueOf(i));
		}
		endTime = System.nanoTime();
		
		System.out.printf("ArrayList 추가 시간: " + (endTime - startTime) + " ns\n");
		
		List<String> stringLinked = new LinkedList<String>();
		
		startTime = System.nanoTime();
		for (int i = 0; i < 10000; i++) {
			stringLinked.add(0, String.valueOf(i));
		}
		endTime = System.nanoTime();
		
		System.out.printf("LinkedList 추가 시간: " + (endTime - startTime) + " ns");

	}

}
