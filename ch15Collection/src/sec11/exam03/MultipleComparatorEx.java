package sec11.exam03;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class ComparatorName implements Comparator<Student> {
	@Override
	public int compare(Student o1, Student o2) {
		if (o1.name.compareTo(o2.name) < 0) 
			return -1;
		else if (o1.name.compareTo(o2.name) == 0) 
			return 0;
		else 
			return 1;
	}
}


class ComparatorId implements Comparator<Student> {
	@Override
	public int compare(Student o1, Student o2) {
		if (o1.id < o2.id) 
			return -1;
		else if (o1.id == o2.id) 
			return 0;
		else 
			return 1;
	}
}


class ComparatorScore implements Comparator<Student> {
	@Override
	public int compare(Student o1, Student o2) {
		if (o1.score < o2.score) 
			return -1;
		else if (o1.score == o2.score)  
			return 0;
		else 
			return 1;
	}
}



public class MultipleComparatorEx {
	
	public static Comparator<Student> BY_NAME = new Comparator<Student>() {
		@Override
		public int compare(Student o1, Student o2) {
			if (o1.name.compareTo(o2.name) < 0) 
				return -1;
			else if (o1.name.compareTo(o2.name) == 0) 
				return 0;
			else 
				return 1;
		}
	};

	public static void main(String[] args) {
		ComparatorName comparatorName = new ComparatorName();
		ComparatorId comparatorId = new ComparatorId();
		ComparatorScore comparatorScore = new ComparatorScore();
		
		
		List<Student> list = Collections.synchronizedList(new ArrayList<Student>());

		list.add(new Student(2, "Alice", 3.8));
		list.add(new Student(1, "Bob", 3.2));
		list.add(new Student(3, "Charlie", 4.0));
		list.add(new Student(4, "David", 3.5));
		
		System.out.println("ArrayList의 전체 요소 출력");
		for (Student s: list) {
			System.out.println(s);
		}
		
		Collections.sort(list, comparatorId);
		System.out.println("id 오름 차순 정렬: \n" + list);
		Collections.sort(list, comparatorName);
		System.out.println("name 오름 차순 정렬: \n" + list);
		Collections.sort(list, comparatorScore);
		System.out.println("score 오름 차순 정렬: \n" + list);
		
		Collections.sort(list, BY_NAME);
		System.out.println("name 오름 차순 정렬: \n" + list);

	}

}
