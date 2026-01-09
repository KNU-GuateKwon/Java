package sec11.exam01;

public class Student extends Person implements Comparable<Student>{
	public int grade;
	
	public Student(String name, int age, int grade) {
		super(name, age);
		this.grade = grade;
	}

	@Override
	public int compareTo(Student o) {
		if (this.grade < o.grade) {
			return -1;
		} else if (this.grade == o.grade) { // 
			if (super.age < o.age) {
				return -1;
			}
			else if (super.age == o.grade)  {
				if (super.name.compareTo(o.name) < 0) {
					return -1;
				} else if (super.name.compareTo(o.name) == 0) {
					return 0;
				} else {
					return 1;
				}
			} else {
				return 1;
			}
		} else {
			return 1;
		}
	}
}
