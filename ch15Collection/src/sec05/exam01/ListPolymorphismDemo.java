package sec05.exam01;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPolymorphismDemo {
	
	public static void printNames(List<String> names) {
		System.out.println("== 이름 목록 출력 ==");
		for (String name : names) {
			System.out.println(name);
		}
		System.out.println();
	}

	public static void main(String[] args) {
		List<String> arrayList = new ArrayList<>();
		arrayList.add("Kim");
		arrayList.add("Lee");
		arrayList.add("Park");
		
		
		List<String> linkedList = new LinkedList<>();
		linkedList.add("Choi");
		linkedList.add("Jung");
		linkedList.add("Han");
		
		printNames(arrayList);
		printNames(linkedList);
	}

}
