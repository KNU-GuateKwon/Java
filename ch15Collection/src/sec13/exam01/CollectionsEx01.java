package sec13.exam01;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class CollectionsEx01 {
	
	public static void printList(String name, List<Person> list) {
		System.out.println(name);
		System.out.println(list);
		System.out.println("----------------------------------------------------");
	}
	public static void main(String[] args) {
		List<Person> myList = new LinkedList<Person>();
		myList.add(new Person("Delta", 1));
		myList.add(new Person("Bravo", 2));
		myList.add(new Person("Echo", 3));
		myList.add(new Person("Alpha", 4));
		myList.add(new Person("Foxtrot", 5));
		myList.add(new Person("Charlie", 6));
		myList.add(new Person("Golf", 7));

		printList("Init order", myList);
		
		
		Collections.shuffle(myList);
		printList("Shuffle", myList);
		
		Collections.reverse(myList);
		printList("reverse", myList);
		
		// Collections.sort(myList, );
		printList("sort asc", myList);
		
		// Collections.sort(myList, Collections.reverseOrder());
		printList("sort desc", myList);
	}
}
