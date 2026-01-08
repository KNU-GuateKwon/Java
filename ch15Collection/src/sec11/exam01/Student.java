package sec11.exam01;

public class Student extends Person implements Comparable<Student>{
	public int grade;
	
	public Student(String name, int age, int grade) {
		super(name, age);
		this.grade = grade;
	}

	@Override
	public int compareTo(Student o) {
		if (grade < o.grade) {
			return -1;
		} else if (grade == o.grade) {
			return 0;
		} else {
			return 1;
		}
	}
}
