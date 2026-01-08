package sec11.exam01;

import java.util.TreeSet;

public class ComparableExample {

	public static void main(String[] args) {
		TreeSet<Person> treeSet = new TreeSet<Person>(Person.BY_NAME);
		
		treeSet.add(new Person("홍길동", 45));
		treeSet.add(new Person("자바", 55));
		treeSet.add(new Person("박지원", 31));
		
		
		for (Person person : treeSet) {
			System.out.println(person.name + " : " + person.age);
		}
		
		TreeSet<Student> studentTreeSet = new TreeSet<Student>();
		
		studentTreeSet.add(new Student("홍길동", 45, 1));
		studentTreeSet.add(new Student("자바", 55, 2));
		studentTreeSet.add(new Student("박지원", 31, 3));
		
		
		for (Student student : studentTreeSet) {
			System.out.println(student.name + " : " + student.age + " : " + student.grade);
		}
		
	}

}
