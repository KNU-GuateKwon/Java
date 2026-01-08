package sec11.exam01;

import java.util.Comparator;

public class Person  {
	public String name;
	public int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public static final Comparator<Person> BY_NAME =
	        Comparator.comparing(e -> e.name);
	
	public static final Comparator<Person> BY_AGE =
	        Comparator.comparing(e -> e.age);

}
